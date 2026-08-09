package com.portfolio.efvp.exception;

/**
 * Represents failures involving EFVP cache operations.
 */
public class CacheException extends EfvpException {

    /**
     * Creates a cache exception.
     *
     * @param message explanation of the cache failure
     */
    public CacheException(String message) {
        super(message);
    }

    /**
     * Creates a cache exception with an underlying cause.
     *
     * @param message explanation of the cache failure
     * @param cause original exception
     */
    public CacheException(
            String message,
            Throwable cause) {

        super(message, cause);
    }
}