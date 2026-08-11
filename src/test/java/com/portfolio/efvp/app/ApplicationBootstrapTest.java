package com.portfolio.efvp.app;

import com.portfolio.efvp.config.ApplicationConfig;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertNotNull;

/**
 * Tests EFVP application bootstrap.
 */
class ApplicationBootstrapTest {

    @Test
    void bootstrapShouldInitializeSuccessfully() {

        ApplicationConfig config =
                ApplicationConfig.load();

        ApplicationBootstrap bootstrap =
                new ApplicationBootstrap(config);

        assertDoesNotThrow(
                bootstrap::initialize
        );
    }

    @Test
    void bootstrapShouldExposeConfiguration() {

        ApplicationConfig config =
                ApplicationConfig.load();

        ApplicationBootstrap bootstrap =
                new ApplicationBootstrap(config);

        assertNotNull(
                bootstrap.getConfig()
        );
    }
}