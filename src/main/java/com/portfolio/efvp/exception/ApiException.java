package com.portfolio.efvp.exception;

/**
 * Represents failures while communicating with an external API.
 */
public class ApiException extends EfvpException {

    private final int statusCode;

    /**
     * Creates an API exception without an HTTP status code.
     *
     * @param message explanation of the failure
     */
    public ApiException(String message) {
        this(message, -1, null);
    }

    /**
     * Creates an API exception with an HTTP status code.
     *
     * @param message explanation of the failure
     * @param statusCode HTTP response status code
     */
    public ApiException(
            String message,
            int statusCode) {

        this(message, statusCode, null);
    }

    /**
     * Creates an API exception with status and underlying cause.
     *
     * @param message explanation of the failure
     * @param statusCode HTTP response status code
     * @param cause original exception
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
     * @return HTTP status code, or -1 when unavailable
     */
    public int getStatusCode() {
        return statusCode;
    }

    /**
     * Returns whether an HTTP status code is available.
     *
     * @return true when a status code exists
     */
    public boolean hasStatusCode() {
        return statusCode > 0;
    }
}