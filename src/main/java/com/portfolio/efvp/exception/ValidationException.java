package com.portfolio.efvp.exception;

/**
 * Represents invalid application or financial input.
 */
public class ValidationException extends EfvpException {

    /**
     * Creates a validation exception.
     *
     * @param message explanation of the validation failure
     */
    public ValidationException(String message) {
        super(message);
    }

    /**
     * Creates a validation exception with an underlying cause.
     *
     * @param message explanation of the validation failure
     * @param cause original exception
     */
    public ValidationException(
            String message,
            Throwable cause) {

        super(message, cause);
    }
}