package com.portfolio.efvp.api;

import com.portfolio.efvp.config.FmpConfig;
import com.portfolio.efvp.config.TreasuryConfig;
import java.time.Duration;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Tests Treasury client construction.
 */
class TreasuryClientTest {

    @Test
    void nullHttpServiceShouldFail() {

        assertThrows(
                IllegalArgumentException.class,
                () -> new TreasuryClient(
                        null,
                        new JsonService(),
                        testFmpConfig(),
                        TreasuryConfig.defaults()
                )
        );
    }

    @Test
    void nullJsonServiceShouldFail() {

        assertThrows(
                IllegalArgumentException.class,
                () -> new TreasuryClient(
                        new HttpService(),
                        null,
                        testFmpConfig(),
                        TreasuryConfig.defaults()
                )
        );
    }

    @Test
    void nullFmpConfigShouldFail() {

        assertThrows(
                IllegalArgumentException.class,
                () -> new TreasuryClient(
                        new HttpService(),
                        new JsonService(),
                        null,
                        TreasuryConfig.defaults()
                )
        );
    }

    @Test
    void nullTreasuryConfigShouldFail() {

        assertThrows(
                IllegalArgumentException.class,
                () -> new TreasuryClient(
                        new HttpService(),
                        new JsonService(),
                        testFmpConfig(),
                        null
                )
        );
    }

    private FmpConfig testFmpConfig() {

        return new FmpConfig(
                FmpConfig.DEFAULT_BASE_URL,
                "test-api-key",
                Duration.ofSeconds(10)
        );
    }
}