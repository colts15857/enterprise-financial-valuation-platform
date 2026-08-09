package com.portfolio.efvp.exception;

/**
 * Represents invalid or missing EFVP configuration.
 */
public class ConfigurationException extends EfvpException {

    /**
     * Creates a configuration exception.
     *
     * @param message explanation of the configuration failure
     */
    public ConfigurationException(String message) {
        super(message);
    }

    /**
     * Creates a configuration exception with an underlying cause.
     *
     * @param message explanation of the configuration failure
     * @param cause original exception
     */
    public ConfigurationException(
            String message,
            Throwable cause) {

        super(message, cause);
    }
}