package com.portfolio.efvp.api;

import com.fasterxml.jackson.databind.JsonNode;
import com.portfolio.efvp.exception.ApiException;
import java.math.BigDecimal;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Tests EFVP JSON parsing and serialization.
 */
class JsonServiceTest {

    private final JsonService jsonService =
            new JsonService();

    @Test
    void shouldParseJsonTree() {

        String json =
                """
                {
                    "symbol": "AAPL",
                    "price": 200.50
                }
                """;

        JsonNode root =
                jsonService.readTree(json);

        assertEquals(
                "AAPL",
                root.path("symbol").asText()
        );

        assertEquals(
                200.50,
                root.path("price").asDouble(),
                0.0001
        );
    }

    @Test
    void invalidJsonShouldThrowApiException() {

        assertThrows(
                ApiException.class,
                () -> jsonService.readTree(
                        "{ invalid json }"
                )
        );
    }

    @Test
    void blankJsonShouldFail() {

        assertThrows(
                IllegalArgumentException.class,
                () -> jsonService.readTree(" ")
        );
    }

    @Test
    void shouldMapJsonToObject() {

        String json =
                """
                {
                    "symbol": "MSFT",
                    "price": 313.03
                }
                """;

        TestCompany company =
                jsonService.read(
                        json,
                        TestCompany.class
                );

        assertEquals(
                "MSFT",
                company.symbol()
        );

        assertEquals(
                new BigDecimal("313.03"),
                company.price()
        );
    }

    @Test
    void shouldSerializeObject() {

        TestCompany company =
                new TestCompany(
                        "AAPL",
                        new BigDecimal("200.50")
                );

        String json =
                jsonService.write(company);

        assertTrue(
                json.contains("\"symbol\":\"AAPL\"")
        );
    }

    /**
     * Simple JSON mapping fixture.
     */
    private record TestCompany(
            String symbol,
            BigDecimal price) {
    }
}