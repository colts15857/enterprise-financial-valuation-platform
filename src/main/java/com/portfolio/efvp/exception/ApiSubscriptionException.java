package com.portfolio.efvp.exception;

/**
 * Represents API plan, entitlement, or subscription restrictions.
 */
public class ApiSubscriptionException extends ApiException {

    public ApiSubscriptionException(
            String message,
            int statusCode) {

        super(message, statusCode);
    }

    public ApiSubscriptionException(
            String message,
            int statusCode,
            Throwable cause) {

        super(message, statusCode, cause);
    }
}