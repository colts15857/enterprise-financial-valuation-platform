package com.portfolio.efvp.util;

import com.portfolio.efvp.exception.ValidationException;
import java.math.BigDecimal;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ValidationUtilsTest {

    @Test
    void requireNonBlankShouldTrimValue() {

        assertEquals(
                "Apple",
                ValidationUtils.requireNonBlank(
                        "  Apple  ",
                        "Company name"
                )
        );
    }

    @Test
    void blankStringShouldFail() {

        assertThrows(
                ValidationException.class,
                () -> ValidationUtils.requireNonBlank(
                        " ",
                        "Company name"
                )
        );
    }

    @Test
    void positiveValueShouldPass() {

        assertEquals(
                new BigDecimal("10"),
                ValidationUtils.requirePositive(
                        new BigDecimal("10"),
                        "Value"
                )
        );
    }

    @Test
    void zeroShouldFailPositiveValidation() {

        assertThrows(
                ValidationException.class,
                () -> ValidationUtils.requirePositive(
                        BigDecimal.ZERO,
                        "Value"
                )
        );
    }

    @Test
    void negativeShouldFailNonNegativeValidation() {

        assertThrows(
                ValidationException.class,
                () -> ValidationUtils.requireNonNegative(
                        new BigDecimal("-1"),
                        "Value"
                )
        );
    }
}