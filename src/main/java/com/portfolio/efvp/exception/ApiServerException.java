package com.portfolio.efvp.exception;

/**
 * Represents failures originating from a remote API server.
 */
public class ApiServerException extends ApiException {

    public ApiServerException(
            String message,
            int statusCode) {

        super(message, statusCode);
    }

    public ApiServerException(
            String message,
            int statusCode,
            Throwable cause) {

        super(message, statusCode, cause);
    }
}