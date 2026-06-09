package com.in28minutes.rest.webservices.restful_web_services.exception;

import com.in28minutes.rest.webservices.restful_web_services.user.PostNotFoundException;
import com.in28minutes.rest.webservices.restful_web_services.user.UserNotFoundException;
import org.jspecify.annotations.Nullable;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import java.time.LocalDateTime;

/*
To make our ErrorDetails class to be used as model for any error and used it over any kind of error our application
thrown we must create a new class who inherits from a special class called 'ResponseEntityExceptionHandler'.

The ResponseEntityExceptionHandler class is the class which manage all the exceptions in Spring and all the exceptions
goes through the function handleException, so, to override this, in our new class
'CustomizedResponseEntityExceptionHandler', we must declare a function similar to that function (same parameters and
return type) as this is the way Spring has expected to send a exception and the result.

Then, inside of this function we must declare our ErrorDetails object and add all the data we want to share as
 error response in our API.

Now, about the annotations.

@ExceptionHandler

The @ExceptionHandler indicates to Spring that the function/Servlet is a exception handler
so all the exceptions of some type must end in this function/servlet.

how we define the exceptions it can handle?
by passing as parameter the class of the exceptions we want to handle, so in this case, as we want to manage all the
exceptions we pass the Exception.class as it is the parent class from all the Exceptions.

@ControllerAdvice

The @ControllerAdvice is an annotations which tells Spring that the class is a Controller, but not a simple Controller but
and Advisor, which means that it overrides/handles Exceptions, InitBinders or ModelAttributes, so, when we add this
annotation to our class Spring will auto-detect it and inject it where it will be needed to be used in our program.
*/
@ControllerAdvice
public class CustomizedResponseEntityExceptionHandler extends ResponseEntityExceptionHandler {

    @ExceptionHandler(Exception.class)
    public final ResponseEntity<ErrorDetails> handleAllException(Exception ex, WebRequest request) throws Exception {
        ErrorDetails errorDetails = new ErrorDetails(LocalDateTime.now(),
                                                     ex.getMessage(),
                                                     request.getDescription(false));

        return new ResponseEntity<>(errorDetails, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    /*
        So, as mentioned above, the handleAllExceptions handles all the exceptions, but there are some cases our
        Exceptions requires a different approach, for example the UserNotFoundException class which we treated before
        need to return a status code of 400 (BAD REQUEST), but as we modify the ControllerAdvice for exceptions it will
        return a 500 (INTERNAL SERVER ERROR) code which is not ideal, so we declare another function/servlet which
        only handles UserNotFoundExceptions and return the specified status code we want.
    */
    @ExceptionHandler({UserNotFoundException.class, PostNotFoundException.class})
    public final ResponseEntity<ErrorDetails> handleUserNotFoundException(Exception ex, WebRequest request) throws Exception {
        ErrorDetails errorDetails = new ErrorDetails(LocalDateTime.now(),
                ex.getMessage(),
                request.getDescription(false));

        return new ResponseEntity<>(errorDetails, HttpStatus.BAD_REQUEST);
    }

    @Override
    protected ResponseEntity<Object> handleMethodArgumentNotValid(
            MethodArgumentNotValidException ex, HttpHeaders headers, HttpStatusCode status, WebRequest request) {

        ErrorDetails errorDetails = new ErrorDetails(LocalDateTime.now(),
                "Total Errors: " + ex.getErrorCount() + " First Error: " + ex.getFieldError().getDefaultMessage(),
                request.getDescription(false));


        return new ResponseEntity<>(errorDetails, HttpStatus.BAD_REQUEST);
    }
}