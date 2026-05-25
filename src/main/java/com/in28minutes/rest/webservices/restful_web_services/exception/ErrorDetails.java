package com.in28minutes.rest.webservices.restful_web_services.exception;

import java.time.LocalDate;
import java.time.LocalDateTime;

/*
    Already if we access a endpoint which return a specific error in case of not find information it returns a specific
    format of this error, format provided by Spring.

    This format is proper and very talkative about the produced error, which is a very important detail when it comes
    to enterprises.

    Spring provides this format:
    {
        timestamp: ...,
        status: 404,
        error: error_detail,
        trace: debug_message,
        message: programer_message,
        path: path_were_error_where_thrown
    }

    We might not be following exactly the same structure as what is defined by Spring, but might have our own custom
    structure, to return a status of what happened to our users.

    So, for this, we build this class "ErrorDetails" to replicate this error format, format which we want to be generic
    for any kind of error our enterprise application can produce.
*/
public class ErrorDetails {

    private LocalDateTime timestamp;
    private String message;
    private String details;

    public ErrorDetails(LocalDateTime timestamp, String message, String details) {
        this.timestamp = timestamp;
        this.message = message;
        this.details = details;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public String getMessage() {
        return message;
    }

    public String getDetails() {
        return details;
    }
}
