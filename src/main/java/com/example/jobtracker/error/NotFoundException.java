package com.example.jobtracker.error;

/**
 * Thrown when resource is not found.
 * RuntimeException means we don't have to declare `throws` everywhere.
 */
public class NotFoundException extends RuntimeException {
    public NotFoundException(String message) {
        super(message);
    }
}
