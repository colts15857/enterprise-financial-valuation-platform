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
            LoggerFactory.getLogger(EfvpApplication.class);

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
                    + "Valuation Platform v0.1.7"
            );

            ApplicationConfig config =
                    ApplicationConfig.load();

            ApplicationBootstrap bootstrap =
                    new ApplicationBootstrap(config);

            bootstrap.initialize();

            LOGGER.info(
                    "EFVP startup completed successfully."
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