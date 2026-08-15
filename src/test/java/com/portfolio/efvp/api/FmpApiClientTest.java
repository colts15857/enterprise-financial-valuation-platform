package com.portfolio.efvp.api;

import com.fasterxml.jackson.databind.JsonNode;
import com.portfolio.efvp.config.FmpConfig;
import com.portfolio.efvp.exception.ApiRateLimitException;
import com.portfolio.efvp.exception.ApiResponseException;
import com.portfolio.efvp.exception.ApiServerException;
import com.portfolio.efvp.exception.ApiSubscriptionException;
import com.portfolio.efvp.support.StubHttpTransport;
import com.portfolio.efvp.support.TestHttpResponses;

import java.time.Duration;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Tests FMP API behavior without contacting the live API.
 */
class FmpApiClientTest {

    @Test
    void companyProfileShouldReturnParsedJson() {

        StubHttpTransport transport =
                new StubHttpTransport();

        transport.enqueue(
                TestHttpResponses.ok(
                        """
                        [
                          {
                            "symbol": "AAPL",
                            "companyName": "Apple Inc.",
                            "price": 210.50,
                            "beta": 1.20
                          }
                        ]
                        """
                )
        );

        FmpApiClient client =
                client(transport);

        JsonNode result =
                client.getCompanyProfile(
                        "aapl"
                );

        assertTrue(result.isArray());

        assertEquals(
                "AAPL",
                result.get(0)
                        .path("symbol")
                        .asText()
        );

        assertEquals(
                1,
                transport.getRequestCount()
        );

        assertTrue(
                transport.getLastUri()
                        .getPath()
                        .contains("profile")
        );
    }

    @Test
    void tickerShouldBeNormalizedBeforeRequest() {

        StubHttpTransport transport =
                new StubHttpTransport();

        transport.enqueue(
                TestHttpResponses.ok(
                        """
                        [
                          {
                            "symbol": "AAPL"
                          }
                        ]
                        """
                )
        );

        client(transport)
                .getCompanyProfile(
                        "aapl"
                );

        String query =
                transport.getLastUri()
                        .getQuery();

        assertTrue(
                query.contains(
                        "symbol=AAPL"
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

        ApiSubscriptionException exception =
                assertThrows(
                        ApiSubscriptionException.class,
                        () -> client(transport)
                                .getEnterpriseValues(
                                        "OXSQ"
                                )
                );

        assertEquals(
                402,
                exception.getStatusCode()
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
                        .getCompanyProfile(
                                "AAPL"
                        )
        );
    }

    @Test
    void status500ShouldThrowServerException() {

        StubHttpTransport transport =
                new StubHttpTransport();

        transport.enqueue(
                TestHttpResponses.response(
                        500,
                        "{}"
                )
        );

        assertThrows(
                ApiServerException.class,
                () -> client(transport)
                        .getCompanyProfile(
                                "AAPL"
                        )
        );
    }

    @Test
    void status503ShouldThrowServerException() {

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
                        .getCashFlowStatements(
                                "AAPL"
                        )
        );
    }

    @Test
    void malformedJsonShouldThrowResponseException() {

        StubHttpTransport transport =
                new StubHttpTransport();

        transport.enqueue(
                TestHttpResponses.ok(
                        "{ definitely-not-valid-json "
                )
        );

        assertThrows(
                ApiResponseException.class,
                () -> client(transport)
                        .getCompanyProfile(
                                "AAPL"
                        )
        );
    }

    @Test
    void emptyArrayShouldThrowResponseException() {

        StubHttpTransport transport =
                new StubHttpTransport();

        transport.enqueue(
                TestHttpResponses.ok(
                        "[]"
                )
        );

        assertThrows(
                ApiResponseException.class,
                () -> client(transport)
                        .getCompanyProfile(
                                "AAPL"
                        )
        );
    }

    private FmpApiClient client(
            HttpTransport transport) {

        return new FmpApiClient(
                transport,
                new JsonService(),
                testConfig()
        );
    }

    private FmpConfig testConfig() {

        return new FmpConfig(
                FmpConfig.DEFAULT_BASE_URL,
                "unit-test-key",
                Duration.ofSeconds(10)
        );
    }
}