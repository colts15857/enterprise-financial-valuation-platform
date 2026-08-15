package com.portfolio.efvp.api;

import com.portfolio.efvp.config.FmpConfig;
import com.portfolio.efvp.config.TreasuryConfig;
import com.portfolio.efvp.exception.ApiRateLimitException;
import com.portfolio.efvp.exception.ApiResponseException;
import com.portfolio.efvp.exception.ApiServerException;
import com.portfolio.efvp.exception.ApiSubscriptionException;
import com.portfolio.efvp.model.TreasuryRate;
import com.portfolio.efvp.support.StubHttpTransport;
import com.portfolio.efvp.support.TestHttpResponses;

import java.math.BigDecimal;
import java.time.Duration;
import java.time.LocalDate;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Tests Treasury retrieval without contacting a live provider.
 */
class TreasuryClientTest {

    @Test
    void treasuryResponseShouldMapToDomainModel() {

        StubHttpTransport transport =
                new StubHttpTransport();

        transport.enqueue(
                TestHttpResponses.ok(
                        """
                        [
                          {
                            "date": "2026-08-12",
                            "year10": 4.25
                          }
                        ]
                        """
                )
        );

        TreasuryRate rate =
                client(transport)
                        .getLatestTenYearRate();

        assertEquals(
                LocalDate.of(
                        2026,
                        8,
                        12
                ),
                rate.date()
        );

        assertEquals(
                0,
                rate.tenYearRate()
                        .compareTo(
                                new BigDecimal(
                                        "0.0425"
                                )
                        )
        );
    }

    @Test
    void status402ShouldThrowSubscriptionException() {

        StubHttpTransport transport =
                new StubHttpTransport();

        transport.enqueue(
                TestHttpResponses.response(
                        402,
                        "{}"
                )
        );

        assertThrows(
                ApiSubscriptionException.class,
                () -> client(transport)
                        .getLatestTenYearRate()
        );
    }

    @Test
    void status429ShouldThrowRateLimitException() {

        StubHttpTransport transport =
                new StubHttpTransport();

        transport.enqueue(
                TestHttpResponses.response(
                        429,
                        "{}"
                )
        );

        assertThrows(
                ApiRateLimitException.class,
                () -> client(transport)
                        .getLatestTenYearRate()
        );
    }

    @Test
    void serverFailureShouldThrowServerException() {

        StubHttpTransport transport =
                new StubHttpTransport();

        transport.enqueue(
                TestHttpResponses.response(
                        503,
                        "{}"
                )
        );

        assertThrows(
                ApiServerException.class,
                () -> client(transport)
                        .getLatestTenYearRate()
        );
    }

    @Test
    void missingTenYearRateShouldThrowResponseException() {

        StubHttpTransport transport =
                new StubHttpTransport();

        transport.enqueue(
                TestHttpResponses.ok(
                        """
                        [
                          {
                            "date": "2026-08-12"
                          }
                        ]
                        """
                )
        );

        assertThrows(
                ApiResponseException.class,
                () -> client(transport)
                        .getLatestTenYearRate()
        );
    }

    @Test
    void invalidDateShouldThrowResponseException() {

        StubHttpTransport transport =
                new StubHttpTransport();

        transport.enqueue(
                TestHttpResponses.ok(
                        """
                        [
                          {
                            "date": "not-a-date",
                            "year10": 4.25
                          }
                        ]
                        """
                )
        );

        assertThrows(
                ApiResponseException.class,
                () -> client(transport)
                        .getLatestTenYearRate()
        );
    }

    private TreasuryClient client(
            HttpTransport transport) {

        return new TreasuryClient(
                transport,
                new JsonService(),
                fmpConfig(),
                TreasuryConfig.defaults()
        );
    }

    private FmpConfig fmpConfig() {

        return new FmpConfig(
                FmpConfig.DEFAULT_BASE_URL,
                "unit-test-key",
                Duration.ofSeconds(10)
        );
    }
}