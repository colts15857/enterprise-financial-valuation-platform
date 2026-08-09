package com.portfolio.efvp.model;

import com.portfolio.efvp.exception.ValidationException;
import java.math.BigDecimal;
import java.util.Objects;

/**
 * Basic market and identity information for a publicly traded company.
 *
 * @param symbol ticker symbol
 * @param companyName company name
 * @param currentPrice current market price per share
 * @param beta equity beta
 */
public record CompanyProfile(
        String symbol,
        String companyName,
        BigDecimal currentPrice,
        double beta) {

    public CompanyProfile {
        symbol = validateSymbol(symbol);

        Objects.requireNonNull(
                companyName,
                "Company name cannot be null."
        );

        companyName = companyName.trim();

        if (companyName.isBlank()) {
            throw new ValidationException(
                    "Company name cannot be blank."
            );
        }

        Objects.requireNonNull(
                currentPrice,
                "Current price cannot be null."
        );

        if (currentPrice.signum() < 0) {
            throw new ValidationException(
                    "Current stock price cannot be negative."
            );
        }

        if (!Double.isFinite(beta)) {
            throw new ValidationException(
                    "Beta must be finite."
            );
        }
    }

    private static String validateSymbol(String value) {

        if (value == null || value.isBlank()) {
            throw new ValidationException(
                    "Ticker symbol cannot be blank."
            );
        }

        return value.trim().toUpperCase();
    }
}