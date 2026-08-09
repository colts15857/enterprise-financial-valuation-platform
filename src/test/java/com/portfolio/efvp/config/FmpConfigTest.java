package com.portfolio.efvp.config;

import com.portfolio.efvp.exception.ConfigurationException;
import java.time.Duration;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Tests FMP configuration.
 */
class FmpConfigTest {

    @AfterEach
    void clearProperties() {

        System.clearProperty("fmp.api.key");
        System.clearProperty("fmp.base.url");
        System.clearProperty("fmp.timeout.seconds");
    }

    @Test
    void shouldNormalizeBaseUrl() {

        FmpConfig config =
                new FmpConfig(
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
    void blankApiKeyShouldBeAllowed() {

        FmpConfig config =
                new FmpConfig(
                        FmpConfig.DEFAULT_BASE_URL,
                        "",
                        Duration.ofSeconds(10)
                );

        assertFalse(config.hasApiKey());
    }

    @Test
    void requireApiKeyShouldFailWithoutKey() {

        FmpConfig config =
                new FmpConfig(
                        FmpConfig.DEFAULT_BASE_URL,
                        "",
                        Duration.ofSeconds(10)
                );

        assertThrows(
            ConfigurationException.class,
                config::requireApiKey
        );
    }

    @Test
    void systemPropertyShouldLoadApiKey() {

        System.setProperty(
                "fmp.api.key",
                "test-property-key"
        );

        FmpConfig config =
                FmpConfig.load();

        assertTrue(config.hasApiKey());

        assertEquals(
                "test-property-key",
                config.requireApiKey()
        );
    }

    @Test
    void insecureUrlShouldFail() {

        assertThrows(
                ConfigurationException.class,
                () -> new FmpConfig(
                        "http://example.com/",
                        "key",
                        Duration.ofSeconds(10)
                )
        );
    }

    @Test
    void zeroTimeoutShouldFail() {

        assertThrows(
            ConfigurationException.class,
            () -> new FmpConfig(
                    FmpConfig.DEFAULT_BASE_URL,
                    "key",
                    Duration.ZERO
                )
        );
    }

    @Test
    void safeDescriptionShouldHideKey() {

        FmpConfig config =
                new FmpConfig(
                        FmpConfig.DEFAULT_BASE_URL,
                        "do-not-print-me",
                        Duration.ofSeconds(10)
                );

        String description =
                config.safeDescription();

        assertTrue(
                description.contains(
                        "apiKeyConfigured=true"
                )
        );

        assertFalse(
                description.contains(
                        "do-not-print-me"
                )
        );
    }
}