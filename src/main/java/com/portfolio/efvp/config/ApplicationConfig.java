package com.portfolio.efvp.config;

import java.util.Objects;

/**
 * Root configuration object for EFVP.
 *
 * @param fmp Financial Modeling Prep configuration
 * @param treasury Treasury-rate configuration
 * @param dcf discounted cash flow configuration
 */
public record ApplicationConfig(
        FmpConfig fmp,
        TreasuryConfig treasury,
        DcfConfig dcf) {

    /**
     * Creates and validates application configuration.
     */
    public ApplicationConfig {

        Objects.requireNonNull(
                fmp,
                "FMP configuration cannot be null."
        );

        Objects.requireNonNull(
                treasury,
                "Treasury configuration cannot be null."
        );

        Objects.requireNonNull(
                dcf,
                "DCF configuration cannot be null."
        );
    }

    /**
     * Loads the complete EFVP configuration.
     *
     * @return application configuration
     */
    public static ApplicationConfig load() {

        return new ApplicationConfig(
                FmpConfig.load(),
                TreasuryConfig.defaults(),
                DcfConfig.defaults()
        );
    }
}