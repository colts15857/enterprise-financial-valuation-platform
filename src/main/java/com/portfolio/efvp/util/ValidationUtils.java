package com.portfolio.efvp.util;

import com.portfolio.efvp.exception.ValidationException;
import java.math.BigDecimal;

/**
 * Shared validation helpers used throughout EFVP.
 */
public final class ValidationUtils {

    private ValidationUtils() {
    }

    /**
     * Validates that a string is not null or blank.
     *
     * @param value value to validate
     * @param fieldName field name used in the error message
     * @return trimmed string
     */
    public static String requireNonBlank(
            String value,
            String fieldName) {

        if (value == null || value.isBlank()) {
            throw new ValidationException(
                    fieldName + " cannot be null or blank."
            );
        }

        return value.trim();
    }

    /**
     * Validates that a BigDecimal is not null.
     *
     * @param value value to validate
     * @param fieldName field name
     * @return validated value
     */
    public static BigDecimal requireNonNull(
            BigDecimal value,
            String fieldName) {

        if (value == null) {
            throw new ValidationException(
                    fieldName + " cannot be null."
            );
        }

        return value;
    }

    /**
     * Requires a value to be zero or greater.
     * @param value
     * @param fieldName field to be validated
     * @return value
     */
    public static BigDecimal requireNonNegative(
            BigDecimal value,
            String fieldName) {

        requireNonNull(value, fieldName);

        if (value.signum() < 0) {
            throw new ValidationException(
                    fieldName + " cannot be negative."
            );
        }

        return value;
    }

    /**
     * Requires a value to be strictly greater than zero.
     */
    public static BigDecimal requirePositive(
            BigDecimal value,
            String fieldName) {

        requireNonNull(value, fieldName);

        if (value.signum() <= 0) {
            throw new ValidationException(
                    fieldName + " must be greater than zero."
            );
        }

        return value;
    }

    /**
     * Validates a decimal rate.
     *
     * @param value rate represented as decimal
     * @param fieldName field name
     */
    public static void requireRate(
            BigDecimal value,
            String fieldName) {

        requireNonNull(value, fieldName);

        if (value.compareTo(BigDecimal.ZERO) < 0
                || value.compareTo(BigDecimal.ONE) >= 0) {

            throw new ValidationException(
                    fieldName
                    + " must be at least 0 and less than 1."
            );
        }
    }

    /**
     * Validates a finite double.
     */
    public static double requireFinite(
            double value,
            String fieldName) {

        if (!Double.isFinite(value)) {
            throw new ValidationException(
                    fieldName + " must be finite."
            );
        }

        return value;
    }
}