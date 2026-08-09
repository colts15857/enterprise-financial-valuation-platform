package com.portfolio.efvp.model;

import com.portfolio.efvp.exception.ValidationException;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Objects;

/**
 * Cash-flow information used for free-cash-flow calculations.
 *
 * @param symbol ticker symbol
 * @param fiscalDate statement fiscal date
 * @param operatingCashFlow cash generated from operating activities
 * @param capitalExpenditure capital expenditure
 */
public record CashFlowStatement(
        String symbol,
        LocalDate fiscalDate,
        BigDecimal operatingCashFlow,
        BigDecimal capitalExpenditure) {

    public CashFlowStatement {

        if (symbol == null || symbol.isBlank()) {
            throw new ValidationException(
                    "Ticker symbol cannot be blank."
            );
        }

        symbol = symbol.trim().toUpperCase();

        Objects.requireNonNull(
                fiscalDate,
                "Fiscal date cannot be null."
        );

        Objects.requireNonNull(
                operatingCashFlow,
                "Operating cash flow cannot be null."
        );

        Objects.requireNonNull(
                capitalExpenditure,
                "Capital expenditure cannot be null."
        );
    }

    /**
     * Calculates unlevered base free cash flow using the current
     * prototype convention.
     *
     * @return operating cash flow minus absolute capital expenditure
     */
    public BigDecimal freeCashFlow() {

        return operatingCashFlow.subtract(
                capitalExpenditure.abs()
        );
    }
}