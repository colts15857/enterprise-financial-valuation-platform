package com.portfolio.efvp.provider;

import com.portfolio.efvp.api.JsonService;
import com.portfolio.efvp.config.ApplicationConfig;
import com.portfolio.efvp.config.DcfConfig;
import com.portfolio.efvp.config.FmpConfig;
import com.portfolio.efvp.config.TreasuryConfig;
import com.portfolio.efvp.model.CompanyProfile;
import com.portfolio.efvp.support.StubHttpTransport;
import com.portfolio.efvp.support.TestHttpResponses;

import java.math.BigDecimal;
import java.time.Duration;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

/**
 * Tests provider composition without live network access.
 */
class ProviderFactoryTest {

    @Test
    void factoryShouldCreateWorkingFmpProvider() {

        StubHttpTransport transport =
                new StubHttpTransport();

        transport.enqueue(
                TestHttpResponses.ok(
                        """
                        [
                          {
                            "symbol": "AAPL",
                            "companyName": "Apple Inc.",
                            "price": 210.50,
                            "beta": 1.18
                          }
                        ]
                        """
                )
        );

        FinancialDataProvider provider =
                ProviderFactory.createFmp(
                        testConfig(),
                        transport,
                        new JsonService()
                );

        assertNotNull(provider);

        CompanyProfile profile =
                provider.getCompanyProfile(
                        "AAPL"
                );

        assertEquals(
                "AAPL",
                profile.symbol()
        );

        assertEquals(
                "Apple Inc.",
                profile.companyName()
        );

        assertEquals(
                0,
                profile.currentPrice()
                        .compareTo(
                                new BigDecimal(
                                        "210.50"
                                )
                        )
        );
    }

    private ApplicationConfig testConfig() {

        FmpConfig fmp =
                new FmpConfig(
                        FmpConfig.DEFAULT_BASE_URL,
                        "unit-test-key",
                        Duration.ofSeconds(10)
                );

        return new ApplicationConfig(
                fmp,
                TreasuryConfig.defaults(),
                DcfConfig.defaults()
        );
    }
}