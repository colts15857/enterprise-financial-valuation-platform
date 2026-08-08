package com.portfolio.efvp.config;

import java.time.Duration;
import java.util.Objects;

/**
 * Stores configuration used to communicate with external financial APIs.
 *
 * <p>The FMP API key is loaded from either the {@code fmp.api.key}
 * Java system property or the {@code FMP_API_KEY} environment variable.</p>
 *
 * @param baseUrl base URL used for Financial Modeling Prep requests
 * @param apiKey Financial Modeling Prep API key
 * @param requestTimeout maximum duration allowed for an HTTP request
 */
public record ApiConfig(
        String baseUrl,
        String apiKey,
        Duration requestTimeout) {

    /**
     * Default Financial Modeling Prep stable API URL.
     */
    public static final String DEFAULT_BASE_URL =
            "https://financialmodelingprep.com/stable/";

    /**
     * Default HTTP request timeout.
     */
    public static final Duration DEFAULT_REQUEST_TIMEOUT =
            Duration.ofSeconds(20);

    /**
     * Creates and validates an API configuration.
     */
    public ApiConfig {
        baseUrl = validateBaseUrl(baseUrl);
        apiKey = normalizeApiKey(apiKey);

        Objects.requireNonNull(
                requestTimeout,
                "Request timeout cannot be null."
        );

        if (requestTimeout.isZero() || requestTimeout.isNegative()) {
            throw new IllegalArgumentException(
                    "Request timeout must be greater than zero."
            );
        }
    }

    /**
     * Loads API configuration from system properties and environment
     * variables.
     *
     * <p>The Java system property is checked first. This makes automated
     * testing and local overrides easier.</p>
     *
     * @return loaded API configuration
     */
    public static ApiConfig load() {
        String apiKey = System.getProperty("fmp.api.key");

        if (apiKey == null || apiKey.isBlank()) {
            apiKey = System.getenv("FMP_API_KEY");
        }

        String baseUrl = System.getProperty(
                "fmp.base.url",
                DEFAULT_BASE_URL
        );

        long timeoutSeconds = readTimeoutSeconds();

        return new ApiConfig(
                baseUrl,
                apiKey,
                Duration.ofSeconds(timeoutSeconds)
        );
    }

    /**
     * Reports whether an API key has been configured.
     *
     * @return true when a nonblank API key is available
     */
    public boolean hasApiKey() {
        return !apiKey.isBlank();
    }

    /**
     * Returns the API key or throws an exception if it is unavailable.
     *
     * <p>This should be called only when an API request is about to be
     * performed. The application can still start without an API key.</p>
     *
     * @return configured FMP API key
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
     * Produces a safe configuration description without exposing the key.
     *
     * @return safe configuration description
     */
    public String safeDescription() {
        return "ApiConfig{"
                + "baseUrl='" + baseUrl + '\''
                + ", apiKeyConfigured=" + hasApiKey()
                + ", requestTimeout=" + requestTimeout
                + '}';
    }

    private static String validateBaseUrl(String value) {
        Objects.requireNonNull(
                value,
                "API base URL cannot be null."
        );

        String normalized = value.trim();

        if (normalized.isEmpty()) {
            throw new IllegalArgumentException(
                    "API base URL cannot be blank."
            );
        }

        if (!normalized.startsWith("https://")) {
            throw new IllegalArgumentException(
                    "API base URL must use HTTPS."
            );
        }

        if (!normalized.endsWith("/")) {
            normalized += "/";
        }

        return normalized;
    }

    private static String normalizeApiKey(String value) {
        return value == null ? "" : value.trim();
    }

    private static long readTimeoutSeconds() {
        String configuredValue = System.getProperty(
                "fmp.timeout.seconds"
        );

        if (configuredValue == null || configuredValue.isBlank()) {
            return DEFAULT_REQUEST_TIMEOUT.toSeconds();
        }

        try {
            long timeout = Long.parseLong(configuredValue);

            if (timeout <= 0) {
                throw new IllegalArgumentException(
                        "FMP timeout must be greater than zero."
                );
            }

            return timeout;

        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException(
                    "FMP timeout must be a valid whole number.",
                    ex
            );
        }
    }
}