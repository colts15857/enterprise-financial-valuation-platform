package com.portfolio.efvp.service;

import com.portfolio.efvp.api.JsonService;
import com.portfolio.efvp.config.ApplicationConfig;
import com.portfolio.efvp.config.DcfConfig;
import com.portfolio.efvp.config.FmpConfig;
import com.portfolio.efvp.config.TreasuryConfig;
import com.portfolio.efvp.model.CompanyProfile;
import com.portfolio.efvp.provider.FinancialDataProvider;
import com.portfolio.efvp.provider.ProviderFactory;
import com.portfolio.efvp.support.StubHttpTransport;
import com.portfolio.efvp.support.TestHttpResponses;

import java.time.Duration;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Tests the financial-data service boundary.
 */
class FinancialDataServiceTest {

    @Test
    void companyProfileShouldFlowThroughProviderBoundary() {

        StubHttpTransport transport =
                new StubHttpTransport();

        transport.enqueue(
                TestHttpResponses.ok(
                        """
                        [
                          {
                            "symbol": "MSFT",
                            "companyName": "Microsoft Corporation",
                            "price": 500.00,
                            "beta": 1.10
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

        FinancialDataService service =
                new FinancialDataService(
                        provider
                );

        CompanyProfile profile =
                service.getCompanyProfile(
                        "msft"
                );

        assertEquals(
                "MSFT",
                profile.symbol()
        );

        assertEquals(
                "Microsoft Corporation",
                profile.companyName()
        );

        assertEquals(
                1,
                transport.getRequestCount()
        );
    }

    @Test
    void nullProviderShouldFail() {

        assertThrows(
                IllegalArgumentException.class,
                () -> new FinancialDataService(
                        null
                )
        );
    }

    private ApplicationConfig testConfig() {

        return new ApplicationConfig(
                new FmpConfig(
                        FmpConfig.DEFAULT_BASE_URL,
                        "unit-test-key",
                        Duration.ofSeconds(10)
                ),
                TreasuryConfig.defaults(),
                DcfConfig.defaults()
        );
    }
}