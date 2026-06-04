package com.in28minutes.rest.webservices.restful_web_services.user;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public class User {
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

    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", birthDate=" + birthDate +
                '}';
    }
}
