package com.portfolio.efvp.app;

import com.portfolio.efvp.config.ApplicationConfig;

/**
 * Main entry point for the Enterprise Financial Valuation Platform.
 *
 * @author Matthew
 */
public final class EfvpApplication {

    /**
     * Prevents this class from being instantiated.
     */
    private EfvpApplication() {
    }

    /**
     * Starts EFVP.
     *
     * @param args command-line arguments
     */
    public static void main(String[] args) {

        ApplicationConfig config =
                ApplicationConfig.load();

        System.out.println(
                "Enterprise Financial Valuation Platform v0.1.3"
        );

        System.out.println(
                "FMP API configured: "
                + config.fmp().hasApiKey()
        );

        System.out.printf(
                "Market return assumption: %.2f%%%n",
                config.dcf()
                        .expectedMarketReturn()
                        * 100
        );

        System.out.printf(
                "Terminal growth assumption: %.2f%%%n",
                config.dcf()
                        .terminalGrowthRate()
                        * 100
        );

        System.out.printf(
                "Forecast period: %d years%n",
                config.dcf()
                        .totalForecastYears()
        );

        System.out.println(
                "Treasury endpoint: "
                + config.treasury().endpoint()
        );
    }
}