package com.in28minutes.rest.webservices.restful_web_services.user;

import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

@Component
public class UserDaoService {
    // JPA/Hibernate > Database
    // UserDaoService > Static List

    private static List<User> users = new ArrayList<>();
    private static int usersCount = 0;

    static {
        users.add(new User(++usersCount, "Adam", LocalDate.now().minusYears(30)));
        users.add(new User(++usersCount, "Eve", LocalDate.now().minusYears(25)));
        users.add(new User(++usersCount, "Jim", LocalDate.now().minusYears(20)));
    }

    public List<User> findAll() {
        return users;
    }

    public User save(User user) {
        user.setId(++usersCount);
        users.add(user);
        return user;
    }

    public User findOne(int id) {
        Predicate<? super User> predicate = user -> user.getId() == id;

        /*
            When we access the endpoint /users/{id} when the {id} value contains a value that is non existing ID for our
            stored users, the return we already defined will throw an exception as it call the findFirst().get() function
            which give us the criteria to determine that always will be a value returned.

        return users.stream().filter(predicate).findFirst().get();

            But in our case, this criteria is wrong as the value does not exist so it will not exist in our database,
            causing an Exception.

            To solve this the get() function is removed and changed for orElse(...) function, which allow us to
            set a default value to be returned in case of not exist a First value in the returned filtered List.

             This way, we will give a return condition to our function, so the User could be a object or null values.
        */
        return users.stream().filter(predicate).findFirst().orElse(null);
    }

    public void deleteById(int id) {
        Predicate<? super User> predicate = user -> user.getId() == id;

        users.removeIf(predicate);
    }
}
