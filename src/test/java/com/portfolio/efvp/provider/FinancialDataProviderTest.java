package com.portfolio.efvp.provider;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Verifies the provider abstraction exists as an interface.
 */
class FinancialDataProviderTest {

    @Test
    void financialDataProviderShouldBeInterface() {

        assertTrue(
                FinancialDataProvider.class.isInterface()
        );
    }
}