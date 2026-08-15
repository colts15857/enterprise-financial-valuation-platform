package com.portfolio.efvp.app;

import com.portfolio.efvp.config.ApplicationConfig;
import com.portfolio.efvp.provider.FinancialDataProvider;
import com.portfolio.efvp.service.FinancialDataService;

import java.util.Objects;

/**
 * Holds the primary runtime components of the EFVP application.
 *
 * @param config application configuration
 * @param financialDataProvider active financial-data provider
 * @param financialDataService financial-data application service
 */
public record ApplicationContext(
        ApplicationConfig config,
        FinancialDataProvider financialDataProvider,
        FinancialDataService financialDataService) {

    public ApplicationContext {

        Objects.requireNonNull(
                config,
                "ApplicationConfig cannot be null."
        );

        Objects.requireNonNull(
                financialDataProvider,
                "FinancialDataProvider cannot be null."
        );

        Objects.requireNonNull(
                financialDataService,
                "FinancialDataService cannot be null."
        );
    }
}