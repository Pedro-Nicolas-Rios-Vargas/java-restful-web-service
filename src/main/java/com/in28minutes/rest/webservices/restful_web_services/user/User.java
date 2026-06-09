package com.in28minutes.rest.webservices.restful_web_services.user;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;
import java.util.List;

/*
    To define a specific class as a blueprint for a table, we must add the @Entity annotation to it.

    NOTE: User is also a special word in databases, so we must change its name for the DB, so we add the parameter
     'name' to the @Entity annotation
*/
@Entity(name = "user_details")
public class User {

    /*
        Jakarta provides a JPA annotations to define special values for our attributes that will be linked with the
        table in the database, for example to link a attribute with an ID we must add the @Id annotation.

        Also, if we let the generation of the database to Spring, we can define some constraints via annotations, for
        example the use of the @GeneratedValue annotation indicates to the database to define this field in the database
        as an auto-incrementable so if a value is inserted the database would increment the value of the id, keeping a
        certain control for this.
    */
    @Id
    @GeneratedValue
    private int id;

    /*
        To define validations Spring implements the Jakarta library which includes many annotations and rules that
        simplifies the way Spring treat values.

        With Jakarta library, we can add annotations to attributes in our class to tell to Spring to apply certain
        validations over that attribute.

        For example, when we create a user from the POST endpoint we can receive a user with empty name which is not
        desirable, to avoid this, we can make use of @Size annotation to tell Spring to evaluate that inputed User has
        at least 2 characters inside of its definition.
    */
    @Size(min = 2, message = "Name should have at least 2 characters")
    @JsonProperty("user_name")
    private String name;

    /*
        Also, we can pass as birthday a date that goes in the future which is not logical, so we can made use of the
        @Past annotation that ensures to validate that the provided date is in the Past.
    */
    @Past(message = "Birth Date should be in the past")
    @JsonProperty("birth_date")
    private LocalDate birthDate;

    /*
        We use the JPA's annotation @OneToMany to define the relationship in the database of our object with another
        table/object, so with it we specify to Spring that one User may retrieve or be related to many Post, so Spring
        if needed, will create a user with all/or some posts retrieved by the DB.

        One parameter that is not necesary to define but recommended is the mappedBy parameter for @OneToMany annotation,
        with it, we tell Spring which is the mirrored object in the Many objects where a relationship will be linked, in
        our case, the mirrored object will be 'user'.

        This mirrored object is just a reference to the actual object which the many objects will access to consult data
        of it.

        Also, we don't want the posts to be part of our JSON Responses every time we call the user(s) so we implement the
        @JsonIgnore annotation
    */
    @OneToMany(mappedBy = "user")
    @JsonIgnore
    private List<Post> posts;
    /*
    JPA requires at least one default constructor for our entities, so we can define it empty by the moment even if we
    never use it.
    */
    protected User() {

    }

    public User(int id, String name, LocalDate birthDate) {
        this.id = id;
        this.name = name;
        this.birthDate = birthDate;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(LocalDate birthDate) {
        this.birthDate = birthDate;
    }

    public List<Post> getPosts() {
        return posts;
    }

    public void setPosts(List<Post> posts) {
        this.posts = posts;
    }

    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", birthDate=" + birthDate +
                '}';
    }
}
