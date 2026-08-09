package com.portfolio.efvp.model;

import com.portfolio.efvp.exception.ValidationException;
import java.math.BigDecimal;
import java.util.Objects;

/**
 * Complete input required for a DCF valuation.
 */
public record DcfInput(
        String symbol,
        BigDecimal baseFreeCashFlow,
        BigDecimal sharesOutstanding,
        BigDecimal totalCash,
        BigDecimal totalDebt,
        BigDecimal discountRate,
        BigDecimal stageOneGrowthRate,
        BigDecimal terminalGrowthRate,
        int stageOneYears,
        int totalForecastYears) {

    public DcfInput {

        if (symbol == null || symbol.isBlank()) {
            throw new ValidationException(
                    "Ticker symbol cannot be blank."
            );
        }

        symbol = symbol.trim().toUpperCase();

        Objects.requireNonNull(baseFreeCashFlow);
        Objects.requireNonNull(sharesOutstanding);
        Objects.requireNonNull(totalCash);
        Objects.requireNonNull(totalDebt);
        Objects.requireNonNull(discountRate);
        Objects.requireNonNull(stageOneGrowthRate);
        Objects.requireNonNull(terminalGrowthRate);

        if (sharesOutstanding.signum() <= 0) {
            throw new ValidationException(
                    "Shares outstanding must be greater than zero."
            );
        }

        if (totalCash.signum() < 0
                || totalDebt.signum() < 0) {

            throw new ValidationException(
                    "Cash and debt cannot be negative."
            );
        }

        if (discountRate.signum() <= 0) {
            throw new ValidationException(
                    "Discount rate must be greater than zero."
            );
        }

        if (terminalGrowthRate.compareTo(discountRate) >= 0) {
            throw new ValidationException(
                    "Terminal growth rate must be below the discount rate."
            );
        }

        if (stageOneYears <= 0) {
            throw new ValidationException(
                    "Stage-one years must be greater than zero."
            );
        }

        if (totalForecastYears < stageOneYears) {
            throw new ValidationException(
                    "Total forecast years cannot be shorter "
                    + "than stage one."
            );
        }
    }

    /**
     * Calculates net debt from the input.
     *
     * @return debt minus cash
     */
    public BigDecimal netDebt() {
        return totalDebt.subtract(totalCash);
    }
}