package com.email.writer.ExceptionHandling.Exceptions;

public class PromptTooLargeException extends RuntimeException {
    public PromptTooLargeException(String message) {
        super(message);
    }
}