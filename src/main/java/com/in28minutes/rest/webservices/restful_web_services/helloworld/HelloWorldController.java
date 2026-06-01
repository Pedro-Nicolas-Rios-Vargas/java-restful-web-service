package com.in28minutes.rest.webservices.restful_web_services.helloworld;

import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.Locale;

// REST API
@RestController
public class HelloWorldController {

    /*
        To made use of our message.properties file we must inject the MessageSource provider which allow us to access
        resource files to extract information
    */
    private MessageSource messageSource;

    public HelloWorldController(MessageSource messageSource) {
        this.messageSource = messageSource;
    }

    //@RequestMapping(method = RequestMethod.GET, path = "hello-world")
    @GetMapping("hello-world")
    public String helloWorld() {
        return "Hello World";
    }

    @GetMapping("hello-world-internationalized")
    public String helloWorldInternationalized() {
        // 1: good.morning.message
        // 2: good.morning.message
        // 3: good.morning.message
        // 4: good.morning.message
        // Example: 'en' - English (Good Morning)
        // Example: 'nl' - Dutch (Goedemorgen)
        // Example: 'fr' - French (Bonjour)
        // Example: 'de' - Deutch (Guten Morgen)

        /*
            (2)
            Thanks to the locale, we can specify to Spring which resource/properties file is going to be used as they
            must be separated by languages/locales.

            Also, when the user provides the Accept-Language, Spring Boot automatically defines the locale for the
            thread that will treat the incoming request, so by using the LocaleContextHolder.getLocale() we must get
            this value already loaded by Spring.
        */
        Locale locale = LocaleContextHolder.getLocale();
        /*
            (1)
            The MessageSource.getMessage function has 3 variants, the one that we use in this case requires 3 parameters:
                - code: Which is a string that must contain the name of the variable declared in our properties file
                - args: In case the data contained in the variable/code has formatted arguments those will be replaced
                        by this args list.
                - defaultMessage: In case the extraction or lookup fails the message returned will be taken from this
                                  value.
                - locale: The language/locale from this value must be taken
        */
        return messageSource.getMessage("good.morning.message", null, "Default Message", locale);
    }

    @GetMapping("hello-world-bean")
    public HelloWorldBean helloWorldBean() {
        return new HelloWorldBean("Hello World");
    }

    // users/{id}/todos/{id}
    @GetMapping(path = "hello-world/path-variable/{name}")
    public HelloWorldBean helloWorldPathVariable(@PathVariable String name)
    {
        return new HelloWorldBean(String.format("Hello World, %s", name));
    }
}
