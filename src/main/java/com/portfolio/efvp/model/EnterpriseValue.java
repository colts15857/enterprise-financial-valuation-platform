package com.portfolio.efvp.model;

import com.portfolio.efvp.exception.ValidationException;
import java.math.BigDecimal;
import java.util.Objects;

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

        if (symbol == null || symbol.isBlank()) {
            throw new ValidationException(
                    "Ticker symbol cannot be blank."
            );
        }

        symbol = symbol.trim().toUpperCase();

        Objects.requireNonNull(
                sharesOutstanding,
                "Shares outstanding cannot be null."
        );

        Objects.requireNonNull(
                totalCash,
                "Total cash cannot be null."
        );

        Objects.requireNonNull(
                totalDebt,
                "Total debt cannot be null."
        );

        if (sharesOutstanding.signum() <= 0) {
            throw new ValidationException(
                    "Shares outstanding must be greater than zero."
            );
        }

        if (totalCash.signum() < 0) {
            throw new ValidationException(
                    "Total cash cannot be negative."
            );
        }

        if (totalDebt.signum() < 0) {
            throw new ValidationException(
                    "Total debt cannot be negative."
            );
        }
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