package com.portfolio.efvp.config;

import com.portfolio.efvp.exception.ConfigurationException;
import java.time.Duration;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Tests Treasury configuration.
 */
class TreasuryConfigTest {

    @Test
    void defaultsShouldUseTreasuryRatesEndpoint() {

        TreasuryConfig config =
                TreasuryConfig.defaults();

        assertEquals(
                "treasury-rates",
                config.endpoint()
        );
    }

    @Test
    void blankEndpointShouldFail() {

        assertThrows(
            ConfigurationException.class,
                () -> new TreasuryConfig(
                        " ",
                        Duration.ofSeconds(10)
                )
        );
    }

    @Test
    void zeroTimeoutShouldFail() {

        assertThrows(
            ConfigurationException.class,
                () -> new TreasuryConfig(
                        "treasury-rates",
                        Duration.ZERO
                )
        );
    }
}