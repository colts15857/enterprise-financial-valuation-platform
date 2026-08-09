package com.portfolio.efvp.model;

import com.portfolio.efvp.exception.ValidationException;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Objects;

/**
 * Selected income-statement information.
 */
public record IncomeStatement(
        String symbol,
        LocalDate fiscalDate,
        BigDecimal revenue,
        BigDecimal operatingIncome,
        BigDecimal netIncome,
        BigDecimal dilutedEps) {

    public IncomeStatement {

        if (symbol == null || symbol.isBlank()) {
            throw new ValidationException(
                    "Ticker symbol cannot be blank."
            );
        }

        symbol = symbol.trim().toUpperCase();

        Objects.requireNonNull(fiscalDate);
        Objects.requireNonNull(revenue);
        Objects.requireNonNull(operatingIncome);
        Objects.requireNonNull(netIncome);
        Objects.requireNonNull(dilutedEps);

        if (revenue.signum() < 0) {
            throw new ValidationException(
                    "Revenue cannot be negative."
            );
        }
    }
}