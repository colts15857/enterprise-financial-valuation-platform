package com.portfolio.efvp.config;

import com.portfolio.efvp.exception.ConfigurationException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Tests DCF configuration.
 */
class DcfConfigTest {

    @Test
    void defaultsShouldMatchCurrentEngine() {

        DcfConfig config =
                DcfConfig.defaults();

        assertEquals(
                0.04687,
                config.fallbackRiskFreeRate(),
                0.000001
        );

        assertEquals(
                0.10,
                config.expectedMarketReturn(),
                0.000001
        );

        assertEquals(
                0.025,
                config.terminalGrowthRate(),
                0.000001
        );

        assertEquals(
                5,
                config.stageOneYears()
        );

        assertEquals(
                10,
                config.totalForecastYears()
        );
    }

    @Test
    void negativeTerminalGrowthShouldFail() {

        assertThrows(
            ConfigurationException.class,
            () -> new DcfConfig(
                    0.04,
                    0.10,
                    -0.01,
                    5,
                    10
            )
        );
    }

    @Test
    void stageOneCannotExceedTotalYears() {

        assertThrows(
            ConfigurationException.class,
                () -> new DcfConfig(
                        0.04,
                        0.10,
                        0.025,
                        11,
                        10
                )
        );
    }
}