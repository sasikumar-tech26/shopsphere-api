package com.shopsphere.exception;

/** Thrown when a product or order id does not exist (becomes HTTP 404). */
public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(String message) {
        super(message);
    }
}
