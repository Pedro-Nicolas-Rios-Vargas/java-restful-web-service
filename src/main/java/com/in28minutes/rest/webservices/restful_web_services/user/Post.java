package com.in28minutes.rest.webservices.restful_web_services.user;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.Size;

@Entity
public class Post {

    @Id
    @GeneratedValue
    private Integer id;

    @Size(min = 10)
    private String description;

    /*
        Same as One to Many, but in this case is the opposite, with this we tell Spring to create a reference to the
        related object which could have many objects like this linked to it.

        One important parameter we can define in an @ManyToOne parameter is the fetch type that Spring do to the DB,
        FetchType.EAGER is the default type assigned by Spring which tells to Spring to, every time the app access
        the DB to get a Post object information it also will retrieve the Users information.

        Another value for this parameter is the FetchType.LAZY which do the opposite, only when the users information
        is required the application will request it to the DB.
    */
    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnore
    private User user;

    public Integer getId() {
        return id;
    }

    public String getDescription() {
        return description;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    protected Post() {
    }

    public Post(Integer id, String description) {
        this.id = id;
        this.description = description;
    }

    @Override
    public String toString() {
        return "Post{" +
                "id=" + id +
                ", description='" + description + '\'' +
                '}';
    }
}
