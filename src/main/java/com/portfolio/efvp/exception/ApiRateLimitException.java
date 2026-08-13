package com.portfolio.efvp.exception;

/**
 * Represents an API rate-limit failure.
 */
public class ApiRateLimitException extends ApiException {

    public ApiRateLimitException(
            String message,
            int statusCode) {

        super(message, statusCode);
    }
}