package com.shopsphere.exception;

/** Thrown when an order cannot be fulfilled, e.g. not enough stock (becomes HTTP 400). */
public class OrderRejectedException extends RuntimeException {
    public OrderRejectedException(String message) {
        super(message);
    }
}
