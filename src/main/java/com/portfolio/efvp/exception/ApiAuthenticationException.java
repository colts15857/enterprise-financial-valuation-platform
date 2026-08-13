package com.portfolio.efvp.exception;

/**
 * Represents API authentication or authorization failures.
 */
public class ApiAuthenticationException extends ApiException {

    public ApiAuthenticationException(
            String message,
            int statusCode) {

        super(message, statusCode);
    }

    public ApiAuthenticationException(
            String message,
            int statusCode,
            Throwable cause) {

        super(message, statusCode, cause);
    }
}