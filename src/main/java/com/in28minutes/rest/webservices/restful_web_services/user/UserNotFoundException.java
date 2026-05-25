package com.in28minutes.rest.webservices.restful_web_services.user;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

/*
    We create a new class UserNotFoundException to be more verbose about the type of error we throw, when is thrown and
    why.

    If we extend to Exception, when this class is thrown, the exception will be a checked one. So, to avoid this we
    extend from RuntimeException.

    But, there is another think we must change. When an exception is thrown, the code returned is 500 (Internal Server Error)
    but this exception which is desired to be thrown must cause a returned code 404 (Not Found) as it is a checked
    exception. So to solve this, we must made use of the @ResponseStatus annotation which allow us to tell to Spring
    that this Exception must return a specific type of code in case of be thrown.

    There's another think to consider when we use Exceptions in our response's system. If we run the application and
    access the endpoint to throw this exception we will se a trace parameter which contains details of the execution
    of this exception, which is something we sometimes don't want to see.

    To solve this is not showed, we must ensure to comment the spring-devtools in our pom.xml or build.gradle and update
    the Maven/Gradle tool, once done we can run our application and repeat the steps to replicate the behavior and now
    we must not see the trace.

    This is a detail added by this dependency for us to isolate and check errors, but when the application goes to
     production the app is converted in a JAR file which will not contain this dependency, so the trace never goes by
     to the final user
*/
@ResponseStatus(code = HttpStatus.NOT_FOUND)
public class UserNotFoundException extends RuntimeException {
    public UserNotFoundException(String message) {
        super(message);
    }
}
