package com.portfolio.efvp.model;

import com.portfolio.efvp.exception.ValidationException;
import com.portfolio.efvp.util.TickerUtils;
import com.portfolio.efvp.util.ValidationUtils;
import java.math.BigDecimal;

/**
 * Represents the complete set of inputs required for a DCF valuation.
 *
 * <p>This object contains already-prepared financial data and valuation
 * assumptions. It does not know how the data was retrieved or cached.</p>
 *
 * @param symbol ticker symbol
 * @param baseFreeCashFlow starting free cash flow
 * @param sharesOutstanding total shares outstanding
 * @param totalCash total cash and cash equivalents
 * @param totalDebt total company debt
 * @param discountRate discount rate represented as a decimal
 * @param stageOneGrowthRate initial projected growth rate
 * @param terminalGrowthRate perpetual terminal growth rate
 * @param stageOneYears number of high-growth forecast years
 * @param totalForecastYears total explicit forecast period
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

    /**
     * Creates and validates DCF input.
     */
    public DcfInput {

        symbol =
                TickerUtils.normalize(symbol);

        baseFreeCashFlow =
                ValidationUtils.requireNonNull(
                        baseFreeCashFlow,
                        "Base free cash flow"
                );

        sharesOutstanding =
                ValidationUtils.requirePositive(
                        sharesOutstanding,
                        "Shares outstanding"
                );

        totalCash =
                ValidationUtils.requireNonNegative(
                        totalCash,
                        "Total cash"
                );

        totalDebt =
                ValidationUtils.requireNonNegative(
                        totalDebt,
                        "Total debt"
                );

        ValidationUtils.requireRate(
                discountRate,
                "Discount rate"
        );

        stageOneGrowthRate =
                ValidationUtils.requireNonNull(
                        stageOneGrowthRate,
                        "Stage-one growth rate"
                );

        ValidationUtils.requireRate(
                terminalGrowthRate,
                "Terminal growth rate"
        );

        if (terminalGrowthRate.compareTo(discountRate) >= 0) {
            throw new ValidationException(
                    "Terminal growth rate must be below "
                    + "the discount rate."
            );
        }

        if (stageOneYears <= 0) {
            throw new ValidationException(
                    "Stage-one years must be greater than zero."
            );
        }

        if (totalForecastYears <= 0) {
            throw new ValidationException(
                    "Total forecast years must be greater than zero."
            );
        }

        if (totalForecastYears < stageOneYears) {
            throw new ValidationException(
                    "Total forecast years cannot be shorter "
                    + "than the stage-one period."
            );
        }
    }

    /**
     * Calculates net debt.
     *
     * <p>A negative result means the company has more cash than debt.</p>
     *
     * @return total debt minus total cash
     */
    public BigDecimal netDebt() {

        return totalDebt.subtract(totalCash);
    }
}