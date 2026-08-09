package com.portfolio.efvp.model;

import com.portfolio.efvp.exception.ValidationException;
import java.math.BigDecimal;
import java.util.Objects;

/**
 * Represents the completed output of a DCF valuation.
 */
public record DcfResult(
        String symbol,
        BigDecimal enterpriseValue,
        BigDecimal equityValue,
        BigDecimal intrinsicValuePerShare,
        BigDecimal currentMarketPrice,
        BigDecimal marginOfSafety) {

    public DcfResult {

        if (symbol == null || symbol.isBlank()) {
            throw new ValidationException(
                    "Ticker symbol cannot be blank."
            );
        }

        symbol = symbol.trim().toUpperCase();

        Objects.requireNonNull(enterpriseValue);
        Objects.requireNonNull(equityValue);
        Objects.requireNonNull(intrinsicValuePerShare);
        Objects.requireNonNull(currentMarketPrice);
        Objects.requireNonNull(marginOfSafety);

        if (enterpriseValue.signum() < 0) {
            throw new ValidationException(
                    "Enterprise value cannot be negative."
            );
        }

        if (intrinsicValuePerShare.signum() < 0) {
            throw new ValidationException(
                    "Intrinsic value per share cannot be negative."
            );
        }

        if (currentMarketPrice.signum() < 0) {
            throw new ValidationException(
                    "Market price cannot be negative."
            );
        }
    }
}