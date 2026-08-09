package com.portfolio.efvp.config;

import com.portfolio.efvp.exception.ConfigurationException;
import java.time.Duration;
import java.util.Objects;

/**
 * Configuration for Treasury-rate retrieval.
 *
 * @param endpoint Treasury-rate API endpoint
 * @param requestTimeout maximum HTTP request duration
 */
public record TreasuryConfig(
        String endpoint,
        Duration requestTimeout) {

    /**
     * Default Treasury endpoint currently provided by FMP.
     */
    public static final String DEFAULT_ENDPOINT =
            "treasury-rates";

    /**
     * Default request timeout.
     */
    public static final Duration DEFAULT_REQUEST_TIMEOUT =
            Duration.ofSeconds(20);

    /**
     * Creates and validates Treasury configuration.
     */
    public TreasuryConfig {

        Objects.requireNonNull(
                endpoint,
                "Treasury endpoint cannot be null."
        );

        endpoint = endpoint.trim();

        if (endpoint.isEmpty()) {
            throw new ConfigurationException(
                    "Treasury endpoint cannot be blank."
            );
        }

        Objects.requireNonNull(
                requestTimeout,
                "Treasury request timeout cannot be null."
        );

        if (requestTimeout.isZero()
                || requestTimeout.isNegative()) {

            throw new ConfigurationException(
                    "Treasury request timeout must be greater than zero."
            );
        }
    }

    /**
     * Returns default Treasury configuration.
     *
     * @return default configuration
     */
    public static TreasuryConfig defaults() {

        return new TreasuryConfig(
                DEFAULT_ENDPOINT,
                DEFAULT_REQUEST_TIMEOUT
        );
    }
}