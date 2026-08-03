package com.portfolio.efvp.architecture;

import com.portfolio.efvp.app.EfvpApplication;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Verifies the initial application package architecture.
 */
class PackageArchitectureTest {

    /**
     * Confirms that the application entry point is stored in the app package.
     */
    @Test
    void applicationShouldBeInAppPackage() {
        assertEquals(
                "com.portfolio.efvp.app",
                EfvpApplication.class.getPackageName()
        );
    }
}