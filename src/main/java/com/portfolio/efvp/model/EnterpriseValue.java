package com.portfolio.efvp.model;

import com.portfolio.efvp.util.TickerUtils;
import com.portfolio.efvp.util.ValidationUtils;
import java.math.BigDecimal;

/**
 * Capital structure information used by the valuation engine.
 *
 * @param symbol ticker symbol
 * @param sharesOutstanding total shares outstanding
 * @param totalCash total cash and cash equivalents
 * @param totalDebt total company debt
 */
public record EnterpriseValue(
        String symbol,
        BigDecimal sharesOutstanding,
        BigDecimal totalCash,
        BigDecimal totalDebt) {

    public EnterpriseValue {

    symbol =
            TickerUtils.normalize(symbol);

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
}

    /**
     * Calculates net debt.
     *
     * <p>A negative result means cash exceeds debt.</p>
     *
     * @return total debt minus total cash
     */
    public BigDecimal netDebt() {
        return totalDebt.subtract(totalCash);
    }
}