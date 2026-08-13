package com.portfolio.efvp.api;

import com.portfolio.efvp.exception.ApiAuthenticationException;
import com.portfolio.efvp.exception.ApiException;
import com.portfolio.efvp.exception.ApiNotFoundException;
import com.portfolio.efvp.exception.ApiRateLimitException;
import com.portfolio.efvp.exception.ApiServerException;
import com.portfolio.efvp.exception.ApiSubscriptionException;

import java.util.Map;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Tests HTTP-status translation into EFVP exceptions.
 */
class ApiErrorHandlerTest {

    @Test
    void status200ShouldPass() {

        assertDoesNotThrow(
                () -> ApiErrorHandler.validate(
                        response(200),
                        "test request"
                )
        );
    }

    @Test
    void status401ShouldThrowAuthenticationException() {

        assertThrows(
                ApiAuthenticationException.class,
                () -> ApiErrorHandler.validate(
                        response(401),
                        "test request"
                )
        );
    }

    @Test
    void status403ShouldThrowAuthenticationException() {

        assertThrows(
                ApiAuthenticationException.class,
                () -> ApiErrorHandler.validate(
                        response(403),
                        "test request"
                )
        );
    }

    @Test
    void status402ShouldThrowSubscriptionException() {

        assertThrows(
                ApiSubscriptionException.class,
                () -> ApiErrorHandler.validate(
                        response(402),
                        "test request"
                )
        );
    }

    @Test
    void status404ShouldThrowNotFoundException() {

        assertThrows(
                ApiNotFoundException.class,
                () -> ApiErrorHandler.validate(
                        response(404),
                        "test request"
                )
        );
    }

    @Test
    void status429ShouldThrowRateLimitException() {

        assertThrows(
                ApiRateLimitException.class,
                () -> ApiErrorHandler.validate(
                        response(429),
                        "test request"
                )
        );
    }

    @Test
    void status500ShouldThrowServerException() {

        assertThrows(
                ApiServerException.class,
                () -> ApiErrorHandler.validate(
                        response(500),
                        "test request"
                )
        );
    }

    @Test
    void unknownClientErrorShouldThrowBaseApiException() {

        assertThrows(
                ApiException.class,
                () -> ApiErrorHandler.validate(
                        response(418),
                        "test request"
                )
        );
    }

    private HttpResponseData response(
            int statusCode) {

        return new HttpResponseData(
                statusCode,
                "{}",
                Map.of()
        );
    }
}