package com.portfolio.efvp.model;

import com.portfolio.efvp.util.TickerUtils;
import com.portfolio.efvp.util.ValidationUtils;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Objects;

/**
 * Represents selected cash-flow statement data used by EFVP.
 *
 * <p>This model is independent of any specific external API and stores
 * financial values using {@link BigDecimal} for precision.</p>
 *
 * @param symbol ticker symbol
 * @param fiscalDate statement fiscal date
 * @param operatingCashFlow net cash provided by operating activities
 * @param capitalExpenditure capital expenditure
 */
public record CashFlowStatement(
        String symbol,
        LocalDate fiscalDate,
        BigDecimal operatingCashFlow,
        BigDecimal capitalExpenditure) {

    /**
     * Creates and validates a cash-flow statement.
     */
    public CashFlowStatement {

        symbol =
                TickerUtils.normalize(symbol);

        Objects.requireNonNull(
                fiscalDate,
                "Fiscal date cannot be null."
        );

        operatingCashFlow =
                ValidationUtils.requireNonNull(
                        operatingCashFlow,
                        "Operating cash flow"
                );

        capitalExpenditure =
                ValidationUtils.requireNonNull(
                        capitalExpenditure,
                        "Capital expenditure"
                );
    }

    /**
     * Calculates free cash flow using the current EFVP convention.
     *
     * <p>Financial APIs commonly report capital expenditure as a negative
     * number. Using {@code abs()} prevents the sign convention of the source
     * data from accidentally increasing free cash flow.</p>
     *
     * <p>The calculation is:</p>
     *
     * <pre>
     * Free Cash Flow =
     * Operating Cash Flow - |Capital Expenditure|
     * </pre>
     *
     * @return calculated free cash flow
     */
    public BigDecimal freeCashFlow() {

        return operatingCashFlow.subtract(
                capitalExpenditure.abs()
        );
    }
}