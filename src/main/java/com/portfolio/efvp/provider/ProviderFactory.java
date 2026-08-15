package com.portfolio.efvp.provider;

import com.portfolio.efvp.api.FmpApiClient;
import com.portfolio.efvp.api.HttpService;
import com.portfolio.efvp.api.HttpTransport;
import com.portfolio.efvp.api.JsonService;
import com.portfolio.efvp.api.TreasuryClient;
import com.portfolio.efvp.config.ApplicationConfig;

/**
 * Creates financial-data provider implementations used by EFVP.
 *
 * <p>This class acts as the composition point for provider-specific
 * dependencies.</p>
 */
public final class ProviderFactory {

    private ProviderFactory() {
    }

    /**
     * Creates the default production financial-data provider.
     *
     * @param config application configuration
     * @return configured financial-data provider
     */
    public static FinancialDataProvider createDefault(
            ApplicationConfig config) {

        if (config == null) {
            throw new IllegalArgumentException(
                    "ApplicationConfig cannot be null."
            );
        }

        return createFmp(
                config,
                new HttpService(),
                new JsonService()
        );
    }

    /**
     * Creates an FMP-backed provider using supplied infrastructure.
     *
     * <p>This overload allows deterministic testing without using
     * the live network.</p>
     *
     * @param config application configuration
     * @param httpTransport HTTP transport
     * @param jsonService JSON service
     * @return configured provider
     */
    public static FinancialDataProvider createFmp(
            ApplicationConfig config,
            HttpTransport httpTransport,
            JsonService jsonService) {

        if (config == null) {
            throw new IllegalArgumentException(
                    "ApplicationConfig cannot be null."
            );
        }

        if (httpTransport == null) {
            throw new IllegalArgumentException(
                    "HttpTransport cannot be null."
            );
        }

        if (jsonService == null) {
            throw new IllegalArgumentException(
                    "JsonService cannot be null."
            );
        }

        FmpApiClient fmpApiClient =
                new FmpApiClient(
                        httpTransport,
                        jsonService,
                        config.fmp()
                );

        TreasuryClient treasuryClient =
                new TreasuryClient(
                        httpTransport,
                        jsonService,
                        config.fmp(),
                        config.treasury()
                );

        return new FmpProvider(
                fmpApiClient,
                treasuryClient
        );
    }
}