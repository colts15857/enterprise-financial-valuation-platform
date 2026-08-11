package com.portfolio.efvp.api;

import com.portfolio.efvp.config.FmpConfig;
import java.time.Duration;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Tests FMP API client construction.
 */
class FmpApiClientTest {

    @Test
    void nullHttpServiceShouldFail() {

        JsonService jsonService =
                new JsonService();

        FmpConfig config =
                testConfig();

        assertThrows(
                IllegalArgumentException.class,
                () -> new FmpApiClient(
                        null,
                        jsonService,
                        config
                )
        );
    }

    @Test
    void nullJsonServiceShouldFail() {

        HttpService httpService =
                new HttpService();

        FmpConfig config =
                testConfig();

        assertThrows(
                IllegalArgumentException.class,
                () -> new FmpApiClient(
                        httpService,
                        null,
                        config
                )
        );
    }

    @Test
    void nullConfigShouldFail() {

        assertThrows(
                IllegalArgumentException.class,
                () -> new FmpApiClient(
                        new HttpService(),
                        new JsonService(),
                        null
                )
        );
    }

    private FmpConfig testConfig() {

        return new FmpConfig(
                FmpConfig.DEFAULT_BASE_URL,
                "test-api-key",
                Duration.ofSeconds(10)
        );
    }
}