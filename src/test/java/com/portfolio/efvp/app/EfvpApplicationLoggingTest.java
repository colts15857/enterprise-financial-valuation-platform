package com.portfolio.efvp.app;

import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static org.junit.jupiter.api.Assertions.assertNotNull;

/**
 * Verifies that the logging subsystem is available.
 */
class EfvpApplicationLoggingTest {

    @Test
    void loggerShouldBeAvailable() {
        Logger logger =
                LoggerFactory.getLogger(EfvpApplication.class);

        assertNotNull(logger);
    }
}