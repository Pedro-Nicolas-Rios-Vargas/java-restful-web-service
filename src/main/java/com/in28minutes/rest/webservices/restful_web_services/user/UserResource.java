package com.in28minutes.rest.webservices.restful_web_services.user;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
public class UserResource {

    private UserDaoService service;

    public UserResource(UserDaoService service) {
        this.service = service;
    }

    @GetMapping("users")
    public List<User> retrieveAllUsers() {
        return service.findAll();
    }

    @GetMapping("users/{id}")
    public User retrieveUserById(@PathVariable int id) {
        User user = service.findOne(id);

        /*
            As we changed the way findOne function return values, we must be certain about the type of value returned,
            so we check if it is null so we could throw a controlled exception.
        */
        if (user == null)
        {
            throw new UserNotFoundException("id: " + id);
        }
        return user;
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
    @PostMapping("users")
    public ResponseEntity<User> createUser(@Valid @RequestBody User user) {
        User saved = service.save(user);

        /*
            ResponseEntity is a class from the http package from Spring Framework that let us return diverse
            types of HTTP Status Codes.

            When we build a REST API, we should always think from the perspective of the consumer of the REST API.

            The consumer of this API is trying to create a User, once a User is created, we returned a status 201 (Created)
            to him, but as an addition, can we return back the URL of the user who is created. For example:

            /users/4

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

    @DeleteMapping("users/{id}")
    public void deleteUser(@PathVariable int id) {
        service.deleteById(id);
    }
}
