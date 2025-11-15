package com.email.writer.ExceptionHandling.Exceptions;

public class GeminiTimeoutException extends RuntimeException {
    public GeminiTimeoutException(String message) {
        super(message);
    }
}