package com.email.writer.ExceptionHandling.Exceptions;

public class SessionInvalidException extends RuntimeException {
    public SessionInvalidException(String message) {
        super(message);
    }
}

