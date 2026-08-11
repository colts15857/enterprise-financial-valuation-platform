package com.portfolio.efvp.model;

import com.portfolio.efvp.exception.ValidationException;
import com.portfolio.efvp.util.TickerUtils;
import com.portfolio.efvp.util.ValidationUtils;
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
        symbol =
            TickerUtils.normalize(symbol);

        companyName =
            ValidationUtils.requireNonBlank(
                    companyName,
                    "Company name"
            );

        currentPrice =
            ValidationUtils.requireNonNegative(
                    currentPrice,
                    "Current price"
            );

        beta =
            ValidationUtils.requireFinite(
                    beta,
                    "Beta"
            );
    }
}