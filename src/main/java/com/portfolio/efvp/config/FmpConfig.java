package com.portfolio.efvp.config;

import java.time.Duration;
import java.util.Objects;

/**
 * Configuration for Financial Modeling Prep API access.
 *
 * @param baseUrl FMP API base URL
 * @param apiKey FMP API key
 * @param requestTimeout maximum HTTP request duration
 */
public record FmpConfig(
        String baseUrl,
        String apiKey,
        Duration requestTimeout) {

    /**
     * Default FMP stable API base URL.
     */
    public static final String DEFAULT_BASE_URL =
            "https://financialmodelingprep.com/stable/";

    /**
     * Default HTTP request timeout.
     */
    public static final Duration DEFAULT_REQUEST_TIMEOUT =
            Duration.ofSeconds(20);

    /**
     * Creates and validates FMP configuration.
     */
    public FmpConfig {
        baseUrl = normalizeBaseUrl(baseUrl);
        apiKey = normalizeApiKey(apiKey);

        Objects.requireNonNull(
                requestTimeout,
                "FMP request timeout cannot be null."
        );

        if (requestTimeout.isZero()
                || requestTimeout.isNegative()) {

            throw new IllegalArgumentException(
                    "FMP request timeout must be greater than zero."
            );
        }
    }

    /**
     * Loads configuration from environment variables and system properties.
     *
     * @return FMP configuration
     */
    public static FmpConfig load() {

        String apiKey =
                System.getProperty("fmp.api.key");

        if (apiKey == null || apiKey.isBlank()) {
            apiKey = System.getenv("FMP_API_KEY");
        }

        String baseUrl =
                System.getProperty(
                        "fmp.base.url",
                        DEFAULT_BASE_URL
                );

        long timeoutSeconds =
                readTimeoutSeconds();

        return new FmpConfig(
                baseUrl,
                apiKey,
                Duration.ofSeconds(timeoutSeconds)
        );
    }

    /**
     * Returns whether an API key is configured.
     *
     * @return true when an API key is available
     */
    public boolean hasApiKey() {
        return !apiKey.isBlank();
    }

    /**
     * Returns the configured API key.
     *
     * @return FMP API key
     * @throws IllegalStateException when no key exists
     */
    public String requireApiKey() {

        if (!hasApiKey()) {
            throw new IllegalStateException(
                    "FMP API key is not configured. "
                    + "Set the FMP_API_KEY environment variable."
            );
        }

        return apiKey;
    }

    /**
     * Returns a description safe for logs.
     *
     * @return redacted configuration description
     */
    public String safeDescription() {

        return "FmpConfig{"
                + "baseUrl='" + baseUrl + '\''
                + ", apiKeyConfigured=" + hasApiKey()
                + ", requestTimeout=" + requestTimeout
                + '}';
    }

    private static String normalizeBaseUrl(
            String value) {

        Objects.requireNonNull(
                value,
                "FMP base URL cannot be null."
        );

        String normalized = value.trim();

        if (normalized.isEmpty()) {
            throw new IllegalArgumentException(
                    "FMP base URL cannot be blank."
            );
        }

        if (!normalized.startsWith("https://")) {
            throw new IllegalArgumentException(
                    "FMP base URL must use HTTPS."
            );
        }

        if (!normalized.endsWith("/")) {
            normalized += "/";
        }

        return normalized;
    }

    private static String normalizeApiKey(
            String value) {

        return value == null
                ? ""
                : value.trim();
    }

    private static long readTimeoutSeconds() {

        String value =
                System.getProperty(
                        "fmp.timeout.seconds"
                );

        if (value == null || value.isBlank()) {
            return DEFAULT_REQUEST_TIMEOUT.toSeconds();
        }

        try {

            long timeout =
                    Long.parseLong(value);

            if (timeout <= 0) {
                throw new IllegalArgumentException(
                        "FMP timeout must be greater than zero."
                );
            }

            return timeout;

        } catch (NumberFormatException ex) {

            throw new IllegalArgumentException(
                    "FMP timeout must be a whole number.",
                    ex
            );
        }
    }
}