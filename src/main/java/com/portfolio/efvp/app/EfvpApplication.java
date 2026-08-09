package com.portfolio.efvp.app;

import com.portfolio.efvp.config.ApplicationConfig;
import com.portfolio.efvp.exception.EfvpException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Main entry point for EFVP.
 */
public final class EfvpApplication {

    private static final Logger LOGGER =
            LoggerFactory.getLogger(
                    EfvpApplication.class
            );

    private EfvpApplication() {
    }

    /**
     * Starts EFVP.
     *
     * @param args command-line arguments
     */
    public static void main(String[] args) {

        try {

            LOGGER.info(
                    "Starting Enterprise Financial "
                    + "Valuation Platform v0.1.6"
            );

            ApplicationConfig config =
                    ApplicationConfig.load();

            LOGGER.info(
                    "FMP API configured: {}",
                    config.fmp().hasApiKey()
            );

            LOGGER.info(
                    "Market return assumption: {}%",
                    config.dcf()
                            .expectedMarketReturn()
                            * 100
            );

            LOGGER.info(
                    "Terminal growth assumption: {}%",
                    config.dcf()
                            .terminalGrowthRate()
                            * 100
            );

            LOGGER.info(
                    "Forecast period: {} years",
                    config.dcf()
                            .totalForecastYears()
            );

            LOGGER.info(
                    "Treasury endpoint: {}",
                    config.treasury()
                            .endpoint()
            );

            LOGGER.info(
                    "EFVP initialization completed successfully."
            );

        } catch (EfvpException ex) {

            LOGGER.error(
                    "EFVP application failure: {}",
                    ex.getMessage()
            );

        } catch (Exception ex) {

            LOGGER.error(
                    "Unexpected application failure.",
                    ex
            );
        }
    }
}