package com.portfolio.efvp.app;

import com.portfolio.efvp.config.ApplicationConfig;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Main entry point for EFVP.
 */
public final class EfvpApplication {

    private static final Logger LOGGER =
            LoggerFactory.getLogger(EfvpApplication.class);

    private EfvpApplication() {
    }

    public static void main(String[] args) {

        LOGGER.info(
                "Starting Enterprise Financial Valuation Platform v0.1.4"
        );

        ApplicationConfig config =
                ApplicationConfig.load();

        LOGGER.info(
                "FMP API configured: {}",
                config.fmp().hasApiKey()
        );

        LOGGER.info(
                "Market return assumption: {}%",
                config.dcf().expectedMarketReturn() * 100
        );

        LOGGER.info(
                "Terminal growth assumption: {}%",
                config.dcf().terminalGrowthRate() * 100
        );

        LOGGER.info(
                "Forecast period: {} years",
                config.dcf().totalForecastYears()
        );

        LOGGER.info(
                "Treasury endpoint: {}",
                config.treasury().endpoint()
        );
    }
}