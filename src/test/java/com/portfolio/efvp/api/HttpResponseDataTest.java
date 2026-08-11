package com.portfolio.efvp.api;

import java.util.Map;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class HttpResponseDataTest {

    @Test
    void status200ShouldBeSuccessful() {

        HttpResponseData response =
                new HttpResponseData(
                        200,
                        "{}",
                        Map.of()
                );

        assertTrue(response.isSuccessful());
    }

    @Test
    void status204ShouldBeSuccessful() {

        HttpResponseData response =
                new HttpResponseData(
                        204,
                        "",
                        Map.of()
                );

        assertTrue(response.isSuccessful());
    }

    @Test
    void status402ShouldNotBeSuccessful() {

        HttpResponseData response =
                new HttpResponseData(
                        402,
                        "{}",
                        Map.of()
                );

        assertFalse(response.isSuccessful());
    }

    @Test
    void status500ShouldNotBeSuccessful() {

        HttpResponseData response =
                new HttpResponseData(
                        500,
                        "{}",
                        Map.of()
                );

        assertFalse(response.isSuccessful());
    }
}