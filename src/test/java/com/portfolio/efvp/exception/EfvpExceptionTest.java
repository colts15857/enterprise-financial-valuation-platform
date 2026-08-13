package com.portfolio.efvp.exception;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Tests the EFVP exception hierarchy.
 */
class EfvpExceptionTest {

    @Test
    void apiExceptionShouldExtendEfvpException() {

        ApiException exception =
                new ApiException(
                        "API failure",
                        402
                );

        assertInstanceOf(
                EfvpException.class,
                exception
        );

        assertEquals(
                402,
                exception.getStatusCode()
        );

        assertTrue(
                exception.hasStatusCode()
        );
    }

    @Test
    void configurationExceptionShouldExtendEfvpException() {

        ConfigurationException exception =
                new ConfigurationException(
                        "Invalid configuration"
                );

        assertInstanceOf(
                EfvpException.class,
                exception
        );
    }

    @Test
    void cacheExceptionShouldExtendEfvpException() {

        assertInstanceOf(
                EfvpException.class,
                new CacheException("Cache failure")
        );
    }

    @Test
    void validationExceptionShouldExtendEfvpException() {

        assertInstanceOf(
                EfvpException.class,
                new ValidationException(
                        "Invalid value"
                )
        );
    }

    @Test
    void valuationExceptionShouldExtendEfvpException() {

        assertInstanceOf(
                EfvpException.class,
                new ValuationException(
                        "DCF failure"
                )
        );
    }
    
    @Test
    void subscriptionExceptionShouldRetain402() {

        ApiSubscriptionException exception =
            new ApiSubscriptionException(
                    "Subscription required",
                    402
            );

        assertEquals(
            402,
            exception.getStatusCode()
        );

        assertInstanceOf(
            ApiException.class,
            exception
    );
}
}