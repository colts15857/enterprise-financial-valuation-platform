package com.portfolio.efvp.util;

import com.portfolio.efvp.exception.ValidationException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class TickerUtilsTest {

    @Test
    void tickerShouldNormalizeToUppercase() {

        assertEquals(
                "OXSQ",
                TickerUtils.normalize("oxsq")
        );
    }

    @Test
    void tickerShouldTrimWhitespace() {

        assertEquals(
                "AAPL",
                TickerUtils.normalize("  AAPL  ")
        );
    }

    @Test
    void hyphenatedTickerShouldBeAccepted() {

        assertEquals(
                "BRK-B",
                TickerUtils.normalize("brk-b")
        );
    }

    @Test
    void blankTickerShouldFail() {

        assertThrows(
                ValidationException.class,
                () -> TickerUtils.normalize(" ")
        );
    }

    @Test
    void malformedTickerShouldFail() {

        assertThrows(
                ValidationException.class,
                () -> TickerUtils.normalize("AAP L!")
        );
    }
}