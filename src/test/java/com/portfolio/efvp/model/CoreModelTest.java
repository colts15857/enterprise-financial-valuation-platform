package com.portfolio.efvp.model;

import com.portfolio.efvp.exception.ValidationException;
import java.math.BigDecimal;
import java.time.LocalDate;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Tests EFVP core financial models.
 */
class CoreModelTest {

    @Test
    void companyProfileShouldNormalizeTicker() {

        CompanyProfile profile =
                new CompanyProfile(
                        "aapl",
                        "Apple Inc.",
                        new BigDecimal("200.50"),
                        1.2
                );

        assertEquals(
                "AAPL",
                profile.symbol()
        );
    }

    @Test
    void enterpriseValueShouldCalculateNegativeNetDebt() {

        EnterpriseValue values =
                new EnterpriseValue(
                        "MSFT",
                        new BigDecimal("7430000000"),
                        new BigDecimal("16513000000"),
                        new BigDecimal("8376000000")
                );

        assertEquals(
                new BigDecimal("-8137000000"),
                values.netDebt()
        );
    }

    @Test
    void cashFlowStatementShouldCalculateFreeCashFlow() {

        CashFlowStatement statement =
                new CashFlowStatement(
                        "MSFT",
                        LocalDate.of(2026, 6, 30),
                        new BigDecimal("14747000000"),
                        new BigDecimal("-8527000000")
                );

        assertEquals(
                new BigDecimal("6220000000"),
                statement.freeCashFlow()
        );
    }

    @Test
    void sharesOutstandingMustBePositive() {

        assertThrows(
                ValidationException.class,
                () -> new EnterpriseValue(
                        "AAPL",
                        BigDecimal.ZERO,
                        BigDecimal.ZERO,
                        BigDecimal.ZERO
                )
        );
    }

    @Test
    void terminalGrowthMustBeBelowDiscountRate() {

        assertThrows(
                ValidationException.class,
                () -> new DcfInput(
                        "AAPL",
                        new BigDecimal("1000000"),
                        new BigDecimal("100000"),
                        BigDecimal.ZERO,
                        BigDecimal.ZERO,
                        new BigDecimal("0.08"),
                        new BigDecimal("0.05"),
                        new BigDecimal("0.09"),
                        5,
                        10
                )
        );
    }
}