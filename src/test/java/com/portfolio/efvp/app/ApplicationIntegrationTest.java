package com.portfolio.efvp.app;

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
import static org.junit.jupiter.api.Assertions.assertNotNull;

/**
 * Tests the complete EFVP financial-data application pipeline.
 */
class ApplicationIntegrationTest {

    @Test
    void applicationShouldRetrieveProfileThroughCompletePipeline() {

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

        ApplicationConfig config =
                testConfig();

        FinancialDataProvider provider =
                ProviderFactory.createFmp(
                        config,
                        transport,
                        new JsonService()
                );

        ApplicationBootstrap bootstrap =
                new ApplicationBootstrap(
                        config,
                        provider
                );

        ApplicationContext context =
                bootstrap.initialize();

        assertNotNull(context);
        assertNotNull(
                context.financialDataService()
        );

        CompanyProfile profile =
                context.financialDataService()
                        .getCompanyProfile(
                                "aapl"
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
                1,
                transport.getRequestCount()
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