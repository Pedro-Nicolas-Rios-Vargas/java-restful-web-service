package com.in28minutes.rest.webservices.restful_web_services.versioning;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class VersioningPersonSbiController {

    /*
        Spring Boot provides us a way to add semantic versioning by adding the parameter 'version' in our method mapping
        annotation, there we can define 3 levels of versions.

        1.2.3
        The '1.' first is the big version, which contains important changes.
        The '2.' second are the versions that implement small changes but not cause major problems.
        The '3' third are the small fixes implemented in base of the other versions.

    */
    /*
    @GetMapping(value = "/{version}/personsbi", version = "1.0.0")
    public PersonV1 getFirstVersionOfPerson()
    {
        return new PersonV1("Bob Charlie");
    }

    @GetMapping(value = "/{version}/personsbi", version = "2.0.0")
    public PersonV2 getSecondVersionOfPerson()
    {
        return new PersonV2(new Name("Bob", "Charlie"));
    }

    @GetMapping(path = "/personsbi", version = "1.0.0")
    public PersonV1 getFirstVersionOfPersonRequestParameter()
    {
        return new PersonV1("Bob Charlie");
    }

    @GetMapping(path = "/personsbi", version = "2.0.0")
    public PersonV2 getSecondVersionOfPersonRequestParameter()
    {
        return new PersonV2(new Name("Bob", "Charlie"));
    }
    */
}
