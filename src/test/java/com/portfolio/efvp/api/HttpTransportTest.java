package com.portfolio.efvp.api;

import com.portfolio.efvp.support.StubHttpTransport;
import com.portfolio.efvp.support.TestHttpResponses;

import java.net.URI;
import java.time.Duration;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Tests the replaceable EFVP HTTP transport abstraction.
 */
class HttpTransportTest {

    @Test
    void stubTransportShouldReturnConfiguredResponse() {

        StubHttpTransport transport =
                new StubHttpTransport();

        transport.enqueue(
                TestHttpResponses.ok(
                        "{\"status\":\"ok\"}"
                )
        );

        HttpResponseData response =
                transport.get(
                        URI.create(
                                "https://example.com/test"
                        ),
                        Duration.ofSeconds(1)
                );

        assertEquals(
                200,
                response.statusCode()
        );

        assertEquals(
                "{\"status\":\"ok\"}",
                response.body()
        );

        assertEquals(
                1,
                transport.getRequestCount()
        );
    }
}