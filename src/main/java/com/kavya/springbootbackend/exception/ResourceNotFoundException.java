package com.kavya.springbootbackend.exception;

// ResourceNotFoundException -> RuntimeException -> Exception -> Throwable (this has getMessage())
public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(String message) {
        super(message);
    }
}
