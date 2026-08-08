package com.portfolio.efvp.config;

import java.time.Duration;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Tests API configuration loading and validation.
 */
class ApiConfigTest {

    @AfterEach
    void clearSystemProperties() {
        System.clearProperty("fmp.api.key");
        System.clearProperty("fmp.base.url");
        System.clearProperty("fmp.timeout.seconds");
    }

    @Test
    void constructorShouldNormalizeBaseUrl() {
        ApiConfig config = new ApiConfig(
                "https://example.com/api",
                " test-key ",
                Duration.ofSeconds(10)
        );

        assertEquals(
                "https://example.com/api/",
                config.baseUrl()
        );

        assertEquals(
                "test-key",
                config.apiKey()
        );
    }

    @Test
    void blankApiKeyShouldBeAllowedAtStartup() {
        ApiConfig config = new ApiConfig(
                ApiConfig.DEFAULT_BASE_URL,
                "",
                Duration.ofSeconds(10)
        );

        assertFalse(config.hasApiKey());
    }

    @Test
    void requireApiKeyShouldFailWhenKeyIsMissing() {
        ApiConfig config = new ApiConfig(
                ApiConfig.DEFAULT_BASE_URL,
                "",
                Duration.ofSeconds(10)
        );

        assertThrows(
                IllegalStateException.class,
                config::requireApiKey
        );
    }

    @Test
    void systemPropertyShouldLoadApiKey() {
        System.setProperty(
                "fmp.api.key",
                "property-test-key"
        );

        ApiConfig config = ApiConfig.load();

        assertTrue(config.hasApiKey());
        assertEquals(
                "property-test-key",
                config.requireApiKey()
        );
    }

    @Test
    void invalidTimeoutShouldBeRejected() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new ApiConfig(
                        ApiConfig.DEFAULT_BASE_URL,
                        "key",
                        Duration.ZERO
                )
        );
    }

    @Test
    void insecureBaseUrlShouldBeRejected() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new ApiConfig(
                        "http://example.com/",
                        "key",
                        Duration.ofSeconds(10)
                )
        );
    }

    @Test
    void safeDescriptionShouldNotRevealApiKey() {
        ApiConfig config = new ApiConfig(
                ApiConfig.DEFAULT_BASE_URL,
                "super-secret-value",
                Duration.ofSeconds(10)
        );

        String description = config.safeDescription();

        assertTrue(description.contains("apiKeyConfigured=true"));
        assertFalse(description.contains("super-secret-value"));
    }
}