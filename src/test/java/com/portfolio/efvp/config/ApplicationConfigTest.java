package com.portfolio.efvp.config;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

/**
 * Tests root EFVP configuration.
 */
class ApplicationConfigTest {

    @Test
    void applicationConfigShouldLoad() {

        ApplicationConfig config =
                ApplicationConfig.load();

        assertNotNull(config.fmp());
        assertNotNull(config.treasury());
        assertNotNull(config.dcf());
    }
}