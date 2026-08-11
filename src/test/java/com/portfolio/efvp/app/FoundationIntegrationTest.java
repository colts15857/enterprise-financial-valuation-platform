package com.portfolio.efvp.app;

import com.portfolio.efvp.model.CashFlowStatement;
import com.portfolio.efvp.model.CompanyProfile;
import com.portfolio.efvp.model.EnterpriseValue;
import java.math.BigDecimal;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

/**
 * Verifies integration between EFVP foundation domain models.
 */
class FoundationIntegrationTest {

    @Test
    void foundationModelsShouldWorkTogether() {

        CompanyProfile profile =
                FoundationDemo.createProfile();

        EnterpriseValue enterpriseValue =
                FoundationDemo.createEnterpriseValue();

        CashFlowStatement cashFlow =
                FoundationDemo.createCashFlowStatement();

        assertNotNull(profile);
        assertNotNull(enterpriseValue);
        assertNotNull(cashFlow);

        assertEquals(
                "MSFT",
                profile.symbol()
        );

        assertEquals(
                new BigDecimal("-8137000000"),
                enterpriseValue.netDebt()
        );

        assertEquals(
                new BigDecimal("6220000000"),
                cashFlow.freeCashFlow()
        );
    }
}