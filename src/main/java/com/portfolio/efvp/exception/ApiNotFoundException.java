package com.portfolio.efvp.exception;

/**
 * Represents a missing remote API resource.
 */
public class ApiNotFoundException extends ApiException {

    public ApiNotFoundException(
            String message,
            int statusCode) {

        super(message, statusCode);
    }
}