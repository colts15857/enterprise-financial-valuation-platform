package com.portfolio.efvp.app;

import com.portfolio.efvp.config.ApplicationConfig;
import com.portfolio.efvp.exception.EfvpException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Main entry point for the Enterprise Financial Valuation Platform.
 */
public final class EfvpApplication {

    private static final Logger LOGGER =
            LoggerFactory.getLogger(
                    EfvpApplication.class
            );

    private EfvpApplication() {
    }

    public static void main(String[] args) {

        try {

            LOGGER.info(
                    "Starting EFVP v0.2.8."
            );

            ApplicationConfig config =
                    ApplicationConfig.load();

            ApplicationBootstrap bootstrap =
                    new ApplicationBootstrap(
                            config
                    );

            ApplicationContext context =
                    bootstrap.initialize();

            LOGGER.info(
                    "EFVP ready. Financial data service initialized: {}",
                    context.financialDataService()
                            != null
            );

        } catch (EfvpException ex) {

            LOGGER.error(
                    "EFVP application failure: {}",
                    ex.getMessage()
            );

        } catch (Exception ex) {

            LOGGER.error(
                    "Unexpected EFVP application failure.",
                    ex
            );
        }
    }
}