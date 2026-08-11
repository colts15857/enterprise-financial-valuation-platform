package com.portfolio.efvp.api;

import java.net.URI;
import java.time.Duration;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertThrows;

class HttpServiceTest {

    @Test
    void nullUriShouldFail() {

        HttpService service =
                new HttpService();

        assertThrows(
                IllegalArgumentException.class,
                () -> service.get(
                        null,
                        Duration.ofSeconds(10)
                )
        );
    }

    @Test
    void zeroTimeoutShouldFail() {

        HttpService service =
                new HttpService();

        assertThrows(
                IllegalArgumentException.class,
                () -> service.get(
                        URI.create(
                                "https://example.com"
                        ),
                        Duration.ZERO
                )
        );
    }

    @Test
    void insecureHttpShouldFail() {

        HttpService service =
                new HttpService();

        assertThrows(
                IllegalArgumentException.class,
                () -> service.get(
                        URI.create(
                                "http://example.com"
                        ),
                        Duration.ofSeconds(10)
                )
        );
    }
}