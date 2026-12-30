package com.portfolio.efvp.integration;

import com.portfolio.efvp.app.ApplicationBootstrap;
import com.portfolio.efvp.app.ApplicationContext;
import com.portfolio.efvp.config.ApplicationConfig;
import com.portfolio.efvp.model.CompanyProfile;
import com.portfolio.efvp.service.FinancialDataService;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Disabled;


/**
 * Manual live integration smoke test for the complete EFVP
 * application financial-data pipeline.
 *
 * <p>This test uses the real production dependency graph and contacts
 * the live Financial Modeling Prep API. It therefore requires:</p>
 *
 * <ul>
 *     <li>an active internet connection</li>
 *     <li>a valid FMP_API_KEY environment variable</li>
 *     <li>access to the requested FMP endpoint</li>
 * </ul>
 *
 * <p>This test is disabled by default so normal Maven builds remain
 * deterministic and independent of external services.</p>
 */

/*
*Flag to turn debugging on and off.
*/
@Disabled("Manual live FMP provider test")

class ApplicationLiveSmokeTest {

    /**
     * Verifies the complete production pipeline by retrieving a live
     * company profile through the application service layer.
     */
    @Test
    void liveApplicationPipelineShouldRetrieveCompanyProfile() {

        ApplicationConfig config =
                ApplicationConfig.load();

        assertTrue(
                config.fmp().hasApiKey(),
                "FMP_API_KEY must be configured before running this test."
        );

        ApplicationBootstrap bootstrap =
                new ApplicationBootstrap(
                        config
                );

        ApplicationContext context =
                bootstrap.initialize();

        assertNotNull(
                context,
                "Application context should be initialized."
        );

        FinancialDataService service =
                context.financialDataService();

        assertNotNull(
                service,
                "FinancialDataService should be initialized."
        );

        String ticker = "AAPL";

        CompanyProfile profile =
                service.getCompanyProfile(
                        ticker
                );

        assertNotNull(
                profile,
                "Company profile should not be null."
        );

        assertEquals(
                ticker,
                profile.symbol()
        );

        assertNotNull(
                profile.companyName()
        );

        assertNotNull(
                profile.currentPrice()
        );

        System.out.println(
                "Live EFVP application smoke test succeeded."
        );

        System.out.println(
                "Ticker: "
                        + profile.symbol()
        );

        System.out.println(
                "Company: "
                        + profile.companyName()
        );

        System.out.println(
                "Current price: "
                        + profile.currentPrice()
        );

        System.out.println(
                "Beta: "
                        + profile.beta()
        );
    }
}