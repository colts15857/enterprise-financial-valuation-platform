package com.portfolio.efvp.exception;

/**
 * Base exception for failures involving an external API.
 */
public class ApiException extends EfvpException {

    private final int statusCode;

    /**
     * Creates an API exception without an HTTP status code.
     *
     * @param message failure description
     */
    public ApiException(String message) {
        this(message, -1, null);
    }

    /**
     * Creates an API exception with an HTTP status code.
     *
     * @param message failure description
     * @param statusCode HTTP status code
     */
    public ApiException(
            String message,
            int statusCode) {

        this(message, statusCode, null);
    }

    /**
     * Creates an API exception with an HTTP status and cause.
     *
     * @param message failure description
     * @param statusCode HTTP status code
     * @param cause underlying cause
     */
    public ApiException(
            String message,
            int statusCode,
            Throwable cause) {

        super(message, cause);
        this.statusCode = statusCode;
    }

    /**
     * Returns the HTTP status code.
     *
     * @return status code, or -1 when unavailable
     */
    public int getStatusCode() {
        return statusCode;
    }

    /**
     * Returns whether this failure has an HTTP status code.
     *
     * @return true when a positive status code exists
     */
    public boolean hasStatusCode() {
        return statusCode > 0;
    }
}