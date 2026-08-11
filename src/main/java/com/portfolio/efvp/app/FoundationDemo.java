package com.portfolio.efvp.app;

import com.portfolio.efvp.model.CashFlowStatement;
import com.portfolio.efvp.model.CompanyProfile;
import com.portfolio.efvp.model.EnterpriseValue;
import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Demonstrates that core EFVP domain models integrate correctly.
 *
 * <p>This class is temporary foundation-level scaffolding and does not
 * perform live API retrieval or a DCF calculation.</p>
 */
public final class FoundationDemo {

    private FoundationDemo() {
    }

    /**
     * Creates a representative company profile.
     *
     * @return example profile
     */
    public static CompanyProfile createProfile() {

        return new CompanyProfile(
                "MSFT",
                "Microsoft Corporation",
                new BigDecimal("313.03"),
                1.50
        );
    }

    /**
     * Creates representative enterprise-value data.
     *
     * @return example enterprise-value model
     */
    public static EnterpriseValue createEnterpriseValue() {

        return new EnterpriseValue(
                "MSFT",
                new BigDecimal("3224874000"),
                new BigDecimal("16513000000"),
                new BigDecimal("8376000000")
        );
    }

    /**
     * Creates representative cash-flow data.
     *
     * @return example cash-flow statement
     */
    public static CashFlowStatement createCashFlowStatement() {

        return new CashFlowStatement(
                "MSFT",
                LocalDate.of(2026, 6, 30),
                new BigDecimal("14747000000"),
                new BigDecimal("-8527000000")
        );
    }
}