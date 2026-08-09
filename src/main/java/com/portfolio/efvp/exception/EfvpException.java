package com.portfolio.efvp.exception;

/**
 * Base exception for all EFVP-specific application failures.
 */
public class EfvpException extends RuntimeException {

    /**
     * Creates an EFVP exception with a message.
     *
     * @param message explanation of the failure
     */
    public EfvpException(String message) {
        super(message);
    }

    /**
     * Creates an EFVP exception with a message and underlying cause.
     *
     * @param message explanation of the failure
     * @param cause original exception that caused the failure
     */
    public EfvpException(String message, Throwable cause) {
        super(message, cause);
    }
}