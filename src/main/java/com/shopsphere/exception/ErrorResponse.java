package com.shopsphere.exception;

/** The JSON shape of every error the API returns. */
public record ErrorResponse(int status, String error, String message) {
}
