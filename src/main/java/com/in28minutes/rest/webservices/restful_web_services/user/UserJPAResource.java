package com.in28minutes.rest.webservices.restful_web_services.user;

import com.in28minutes.rest.webservices.restful_web_services.jpa.PostRepository;
import com.in28minutes.rest.webservices.restful_web_services.jpa.UserRepository;
import jakarta.validation.Valid;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.server.mvc.WebMvcLinkBuilder;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.Optional;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@RestController
public class UserJPAResource {

    private UserRepository repository;
    private PostRepository postRepository;
    private UserDaoService service;

    public UserJPAResource(UserDaoService service, UserRepository repository, PostRepository postRepository) {
        this.repository = repository;
        this.service = service;
        this.postRepository = postRepository;
    }

    @GetMapping("/jpa/users")
    public List<User> retrieveAllUsers() {
        return repository.findAll();
    }

    // http://localhost:8080/jpa/users

    /*
        To implement HATEOAS in our REST API we must embed a few links in our response, to do this we have this two
         classes:
        - EntityModel
        - WebMvcLinkBuilder

        We don't want to make us change to the structure of every bean so we would make use of EntityModel<User>
    */
    @GetMapping("/jpa/users/{id}")
    public EntityModel<User> retrieveUserById(@PathVariable int id) {
        Optional<User> user = repository.findById(id);

        /*
            As we changed the way findOne function return values, we must be certain about the type of value returned,
            so we check if it is null so we could throw a controlled exception.
        */
        if (user.isEmpty())
            throw new UserNotFoundException("id: " + id);

        EntityModel<User> entityModel = EntityModel.of(user.get());
        /*
            Once we wrapped our User object in an EntityModel we can add links but for this we must use the other class
            mentioned above, WebMvcLinkBuilder

            Also, we want to get reference to our own class and methods, to do this we must import the static methods
            'methodOn' and 'linkTo' from the class WebMvcLinkBuilder:

            import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
            import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

            The 'methodOn' method let us get, by passing a class object, an object of the class passed, which allow us
            to call its methods, this method also do some background work listing the classes and methods that will be
            added via WebMvcLinkBuilder.

            From this we made use of 'linkTo' method which is a factory method for WebMvcLinkBuilder objects, his
             parameters are the return values of the functions we want to add in the HATEOAS REST API actions.
        */
        WebMvcLinkBuilder link = linkTo(methodOn(this.getClass()).retrieveAllUsers());
        /*
            After extracting and make a definition (WebMvcLinkBuilder) for our HATEOAS action list we must add that
            link in our EntityModel, this is done via using the EntityModel.add() function which expects an Hateoas.Link
            object which we can build by calling the WebMvcLinkBuilder.withRel(...) function.

            The WebMvcLinkBuilder.withRel(...) expects a String parameter that must be the name reference for this
            link, this is only a description like of the action that the link do.

            So, as the WebMvcLinkBuilder generated is the link to retrieve all users we will call it 'all-users'.
        */
        entityModel.add(link.withRel("all-users"));

        return entityModel;
    }

    /*
        To implement a embedded functionality in Spring Boot, we must add the dependency:

		<dependency>
			<groupId>org.springframework.boot</groupId>
			<artifactId>spring-boot-starter-validation</artifactId>
		</dependency>

		This dependency activates de functionality where Spring at the momento to detect a parameter, return data or any
		other data type marked with @Valid annotation, will execute the validations defined inside the object/type
		attributes.
    */
    @PostMapping("/jpa/users")
    public ResponseEntity<User> createUser(@Valid @RequestBody User user) {
        User saved = repository.save(user);

        /*
            ResponseEntity is a class from the http package from Spring Framework that let us return diverse
            types of HTTP Status Codes.

            When we build a REST API, we should always think from the perspective of the consumer of the REST API.

            The consumer of this API is trying to create a User, once a User is created, we returned a status 201 (Created)
            to him, but as an addition, can we return back the URL of the user who is created. For example:

            /jpa/users/4

            But, how can we implement it in here?

            Usually, whenever we want to return a URL of a created resource there is a specific HTTP header we need to
            make use of, that header is called "location".

            The ResponseEntity.created method actually accepts a URL locations, which means Spring already builds the
            header in the response with the url we provide.

            Spring Controller actually comes with a class called ServledUriComponentsBuilder, which provides a
            context of the function (Servlet) in execution so with it we can get the current request path, append some
            pattern in this case '/{id}' and when we build this new path we provides the value that will substitute this
            pattern variable.
        */
        URI location = ServletUriComponentsBuilder
                            .fromCurrentRequest()
                            .path("/{id}")
                            .buildAndExpand(saved.getId())
                            .toUri();
        return ResponseEntity.created(location).build();
    }

    @DeleteMapping("/jpa/users/{id}")
    public void deleteUser(@PathVariable int id) {
        repository.deleteById(id);
    }

    @GetMapping("/jpa/users/{id}/posts")
    public List<Post> retrievePostsForUser(@PathVariable int id) {
        Optional<User> user = repository.findById(id);

        /*
            As we changed the way findOne function return values, we must be certain about the type of value returned,
            so we check if it is null so we could throw a controlled exception.
        */
        if (user.isEmpty())
            throw new UserNotFoundException("id: " + id);

        return user.get().getPosts();
    }

    @GetMapping("/jpa/users/{userId}/posts/{postId}")
    public Post retrievePostsForUser(@PathVariable int userId, @PathVariable int postId) {
        Optional<User> user = repository.findById(userId);

        /*
            As we changed the way findOne function return values, we must be certain about the type of value returned,
            so we check if it is null so we could throw a controlled exception.
        */
        if (user.isEmpty())
            throw new UserNotFoundException("id: " + userId);

        Optional<Post> post = postRepository.findById(postId);
        if (post.isEmpty())
            throw new PostNotFoundException("id: " + postId);

        return post.get();
    }

    @PostMapping("/jpa/users/{id}/posts")
    public ResponseEntity<Object> createPostForUser(@PathVariable int id, @RequestBody Post post) {
        Optional<User> user = repository.findById(id);

        /*
            As we changed the way findOne function return values, we must be certain about the type of value returned,
            so we check if it is null so we could throw a controlled exception.
        */
        if (user.isEmpty())
            throw new UserNotFoundException("id: " + id);

        post.setUser(user.get());

        Post savedPost = postRepository.save(post);

        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(savedPost.getId())
                .toUri();

        return ResponseEntity.created(location).build();
    }
}
