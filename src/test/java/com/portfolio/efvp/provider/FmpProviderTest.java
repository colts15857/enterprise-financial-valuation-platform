package com.portfolio.efvp.provider;

import com.portfolio.efvp.api.FmpApiClient;
import com.portfolio.efvp.api.HttpService;
import com.portfolio.efvp.api.JsonService;
import com.portfolio.efvp.api.TreasuryClient;
import com.portfolio.efvp.config.FmpConfig;
import com.portfolio.efvp.config.TreasuryConfig;

import java.time.Duration;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Tests FMP provider construction.
 */
class FmpProviderTest {

    @Test
    void nullFmpClientShouldFail() {

        assertThrows(
                IllegalArgumentException.class,
                () -> new FmpProvider(
                        null,
                        treasuryClient()
                )
        );
    }

    @Test
    void nullTreasuryClientShouldFail() {

        assertThrows(
                IllegalArgumentException.class,
                () -> new FmpProvider(
                        fmpClient(),
                        null
                )
        );
    }

    private FmpApiClient fmpClient() {

        return new FmpApiClient(
                new HttpService(),
                new JsonService(),
                fmpConfig()
        );
    }

    private TreasuryClient treasuryClient() {

        return new TreasuryClient(
                new HttpService(),
                new JsonService(),
                fmpConfig(),
                TreasuryConfig.defaults()
        );
    }

    private FmpConfig fmpConfig() {

        return new FmpConfig(
                FmpConfig.DEFAULT_BASE_URL,
                "test-api-key",
                Duration.ofSeconds(10)
        );
    }
}