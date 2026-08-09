package com.portfolio.efvp.model;

import com.portfolio.efvp.exception.ValidationException;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Objects;

/**
 * Treasury yield information used as the risk-free rate.
 *
 * @param date rate observation date
 * @param tenYearRate 10-year Treasury yield represented as a decimal
 */
public record TreasuryRate(
        LocalDate date,
        BigDecimal tenYearRate) {

    public TreasuryRate {

        Objects.requireNonNull(
                date,
                "Treasury rate date cannot be null."
        );

        Objects.requireNonNull(
                tenYearRate,
                "Treasury rate cannot be null."
        );

        if (tenYearRate.signum() < 0) {
            throw new ValidationException(
                    "Treasury rate cannot be negative."
            );
        }
    }
}