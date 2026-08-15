package com.portfolio.efvp.app;

import com.portfolio.efvp.config.ApplicationConfig;
import com.portfolio.efvp.provider.FinancialDataProvider;
import com.portfolio.efvp.provider.ProviderFactory;
import com.portfolio.efvp.service.FinancialDataService;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Initializes EFVP application dependencies.
 */
public final class ApplicationBootstrap {

    private static final Logger LOGGER =
            LoggerFactory.getLogger(
                    ApplicationBootstrap.class
            );

    private final ApplicationConfig config;
    private final FinancialDataProvider provider;

    /**
     * Creates the production application bootstrap.
     *
     * @param config application configuration
     */
    public ApplicationBootstrap(
            ApplicationConfig config) {

        this(
                config,
                ProviderFactory.createDefault(
                        config
                )
        );
    }

    /**
     * Creates a bootstrap with an explicitly supplied provider.
     *
     * <p>This constructor supports deterministic integration testing.</p>
     *
     * @param config application configuration
     * @param provider financial-data provider
     */
    public ApplicationBootstrap(
            ApplicationConfig config,
            FinancialDataProvider provider) {

        if (config == null) {
            throw new IllegalArgumentException(
                    "ApplicationConfig cannot be null."
            );
        }

        if (provider == null) {
            throw new IllegalArgumentException(
                    "FinancialDataProvider cannot be null."
            );
        }

        this.config = config;
        this.provider = provider;
    }

    /**
     * Initializes the EFVP application runtime.
     *
     * @return initialized application context
     */
    public ApplicationContext initialize() {

        LOGGER.info(
                "Initializing EFVP application."
        );

        LOGGER.info(
                "FMP API configured: {}",
                config.fmp().hasApiKey()
        );

        LOGGER.info(
                "Treasury endpoint configured: {}",
                config.treasury().endpoint()
        );

        FinancialDataService financialDataService =
                new FinancialDataService(
                        provider
                );

        ApplicationContext context =
                new ApplicationContext(
                        config,
                        provider,
                        financialDataService
                );

        LOGGER.info(
                "EFVP application initialization complete."
        );

        return context;
    }

    public ApplicationConfig getConfig() {
        return config;
    }
}