package com.portfolio.efvp.app;

import com.portfolio.efvp.config.ApplicationConfig;
import com.portfolio.efvp.exception.EfvpException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Coordinates EFVP startup and foundation initialization.
 */
public final class ApplicationBootstrap {

    private static final Logger LOGGER =
            LoggerFactory.getLogger(ApplicationBootstrap.class);

    private final ApplicationConfig config;

    /**
     * Creates an application bootstrap instance.
     *
     * @param config root application configuration
     */
    public ApplicationBootstrap(
            ApplicationConfig config) {

        if (config == null) {
            throw new IllegalArgumentException(
                    "Application configuration cannot be null."
            );
        }

        this.config = config;
    }

    /**
     * Initializes the current EFVP foundation.
     */
    public void initialize() {

        LOGGER.info(
                "Initializing EFVP foundation."
        );

        logConfigurationState();

        LOGGER.info(
                "EFVP foundation initialized successfully."
        );
    }

    /**
     * Returns the root application configuration.
     *
     * @return application configuration
     */
    public ApplicationConfig getConfig() {
        return config;
    }

    private void logConfigurationState() {

        LOGGER.info(
                "FMP API configured: {}",
                config.fmp().hasApiKey()
        );

        LOGGER.info(
                "Treasury endpoint: {}",
                config.treasury().endpoint()
        );

        LOGGER.info(
                "Expected market return: {}%",
                config.dcf()
                        .expectedMarketReturn()
                        * 100
        );

        LOGGER.info(
                "Terminal growth rate: {}%",
                config.dcf()
                        .terminalGrowthRate()
                        * 100
        );

        LOGGER.info(
                "Forecast period: {} years",
                config.dcf()
                        .totalForecastYears()
        );
    }
}