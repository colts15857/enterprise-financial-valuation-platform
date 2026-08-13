package com.portfolio.efvp.api;

import com.portfolio.efvp.exception.ApiAuthenticationException;
import com.portfolio.efvp.exception.ApiException;
import com.portfolio.efvp.exception.ApiNotFoundException;
import com.portfolio.efvp.exception.ApiRateLimitException;
import com.portfolio.efvp.exception.ApiServerException;
import com.portfolio.efvp.exception.ApiSubscriptionException;

/**
 * Converts HTTP response statuses into EFVP API exceptions.
 */
public final class ApiErrorHandler {

    private ApiErrorHandler() {
    }

    /**
     * Validates an HTTP response.
     *
     * @param response HTTP response
     * @param resourceDescription human-readable request description
     */
    public static void validate(
            HttpResponseData response,
            String resourceDescription) {

        if (response == null) {
            throw new ApiException(
                    "No HTTP response was received for "
                    + resourceDescription
                    + "."
            );
        }

        if (response.isSuccessful()) {
            return;
        }

        int status =
                response.statusCode();

        String message =
                "Request failed for "
                + resourceDescription
                + " with HTTP status "
                + status
                + ".";

        switch (status) {

            case 401, 403 ->
                throw new ApiAuthenticationException(
                        message,
                        status
                );

            case 402 ->
                throw new ApiSubscriptionException(
                        message,
                        status
                );

            case 404 ->
                throw new ApiNotFoundException(
                        message,
                        status
                );

            case 429 ->
                throw new ApiRateLimitException(
                        message,
                        status
                );

            default -> {

                if (status >= 500
                        && status <= 599) {

                    throw new ApiServerException(
                            message,
                            status
                    );
                }

                throw new ApiException(
                        message,
                        status
                );
            }
        }
    }
}