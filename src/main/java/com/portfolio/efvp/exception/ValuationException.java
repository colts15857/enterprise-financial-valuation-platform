package com.portfolio.efvp.exception;

/**
 * Represents failures during financial valuation calculations.
 */
public class ValuationException extends EfvpException {

    /**
     * Creates a valuation exception.
     *
     * @param message explanation of the valuation failure
     */
    public ValuationException(String message) {
        super(message);
    }

    /**
     * Creates a valuation exception with an underlying cause.
     *
     * @param message explanation of the valuation failure
     * @param cause original exception
     */
    public ValuationException(
            String message,
            Throwable cause) {

        super(message, cause);
    }
}