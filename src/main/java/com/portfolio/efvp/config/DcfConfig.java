package com.portfolio.efvp.config;

import com.portfolio.efvp.exception.ConfigurationException;

/**
 * Stores configurable assumptions for discounted cash flow valuation.
 *
 * @param fallbackRiskFreeRate emergency risk-free rate
 * @param expectedMarketReturn expected long-term market return
 * @param terminalGrowthRate perpetual growth assumption
 * @param stageOneYears high-growth forecast period
 * @param totalForecastYears total explicit forecast period
 */
public record DcfConfig(
        double fallbackRiskFreeRate,
        double expectedMarketReturn,
        double terminalGrowthRate,
        int stageOneYears,
        int totalForecastYears) {

    /**
     * Emergency fallback risk-free rate.
     */
    public static final double DEFAULT_FALLBACK_RISK_FREE_RATE =
            0.04687;

    /**
     * Long-run expected market return.
     */
    public static final double DEFAULT_MARKET_RETURN =
            0.10;

    /**
     * Gordon Growth terminal assumption.
     */
    public static final double DEFAULT_TERMINAL_GROWTH_RATE =
            0.025;

    /**
     * High-growth period.
     */
    public static final int DEFAULT_STAGE_ONE_YEARS =
            5;

    /**
     * Total explicit forecast period.
     */
    public static final int DEFAULT_TOTAL_FORECAST_YEARS =
            10;

    /**
     * Creates and validates DCF configuration.
     */
    public DcfConfig {

        validateRate(
                fallbackRiskFreeRate,
                "Fallback risk-free rate"
        );

        validateRate(
                expectedMarketReturn,
                "Expected market return"
        );

        validateRate(
                terminalGrowthRate,
                "Terminal growth rate"
        );

        if (stageOneYears <= 0) {

            throw new ConfigurationException(
                    "Stage-one years must be greater than zero."
            );
        }

        if (totalForecastYears <= 0) {

            throw new ConfigurationException(
                    "Total forecast years must be greater than zero."
            );
        }

        if (stageOneYears > totalForecastYears) {

            throw new ConfigurationException(
                    "Stage-one years cannot exceed total forecast years."
            );
        }
    }

    /**
     * Returns default valuation assumptions.
     *
     * @return default DCF configuration
     */
    public static DcfConfig defaults() {

        return new DcfConfig(
                DEFAULT_FALLBACK_RISK_FREE_RATE,
                DEFAULT_MARKET_RETURN,
                DEFAULT_TERMINAL_GROWTH_RATE,
                DEFAULT_STAGE_ONE_YEARS,
                DEFAULT_TOTAL_FORECAST_YEARS
        );
    }

    private static void validateRate(
            double value,
            String fieldName) {

        if (!Double.isFinite(value)) {

            throw new ConfigurationException(
                    fieldName + " must be finite."
            );
        }

        if (value < 0.0 || value >= 1.0) {

            throw new ConfigurationException(
                    fieldName
                    + " must be at least 0 and less than 1."
            );
        }
    }
}