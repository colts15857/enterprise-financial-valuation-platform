package com.portfolio.efvp.model;

import com.portfolio.efvp.exception.ValidationException;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Objects;

/**
 * Selected balance-sheet information for company analysis.
 */
public record BalanceSheet(
        String symbol,
        LocalDate fiscalDate,
        BigDecimal cashAndEquivalents,
        BigDecimal totalDebt,
        BigDecimal totalAssets,
        BigDecimal totalLiabilities) {

    public BalanceSheet {

        if (symbol == null || symbol.isBlank()) {
            throw new ValidationException(
                    "Ticker symbol cannot be blank."
            );
        }

        symbol = symbol.trim().toUpperCase();

        Objects.requireNonNull(fiscalDate);
        Objects.requireNonNull(cashAndEquivalents);
        Objects.requireNonNull(totalDebt);
        Objects.requireNonNull(totalAssets);
        Objects.requireNonNull(totalLiabilities);

        if (cashAndEquivalents.signum() < 0
                || totalDebt.signum() < 0
                || totalAssets.signum() < 0
                || totalLiabilities.signum() < 0) {

            throw new ValidationException(
                    "Balance-sheet values cannot be negative."
            );
        }
    }
}