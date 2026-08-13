package com.portfolio.efvp.exception;

/**
 * Represents an unexpected or malformed API response.
 */
public class ApiResponseException extends ApiException {

    public ApiResponseException(
            String message) {

        super(message);
    }

    public ApiResponseException(
            String message,
            Throwable cause) {

        super(message, -1, cause);
    }
}