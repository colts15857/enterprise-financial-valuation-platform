package com.portfolio.efvp.app;

import com.portfolio.efvp.api.JsonService;
import com.portfolio.efvp.config.ApplicationConfig;
import com.portfolio.efvp.config.DcfConfig;
import com.portfolio.efvp.config.FmpConfig;
import com.portfolio.efvp.config.TreasuryConfig;
import com.portfolio.efvp.provider.FinancialDataProvider;
import com.portfolio.efvp.provider.ProviderFactory;
import com.portfolio.efvp.service.FinancialDataService;
import com.portfolio.efvp.support.StubHttpTransport;

import java.time.Duration;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Tests the EFVP application runtime context.
 */
class ApplicationContextTest {

    /**
     * Verifies that a valid application context can be created.
     */
    @Test
    void validContextShouldBeCreated() {

        ApplicationConfig config =
                testConfig();

        FinancialDataProvider provider =
                testProvider(config);

        FinancialDataService service =
                new FinancialDataService(
                        provider
                );

        ApplicationContext context =
                new ApplicationContext(
                        config,
                        provider,
                        service
                );

        assertNotNull(context);

        assertSame(
                config,
                context.config()
        );

        assertSame(
                provider,
                context.financialDataProvider()
        );

        assertSame(
                service,
                context.financialDataService()
        );
    }

    /**
     * Verifies that a null configuration is rejected.
     */
    @Test
    void nullConfigShouldFail() {

        ApplicationConfig config =
                testConfig();

        FinancialDataProvider provider =
                testProvider(config);

        FinancialDataService service =
                new FinancialDataService(
                        provider
                );

        assertThrows(
                NullPointerException.class,
                () -> new ApplicationContext(
                        null,
                        provider,
                        service
                )
        );
    }

    /**
     * Verifies that a null provider is rejected.
     */
    @Test
    void nullProviderShouldFail() {

        ApplicationConfig config =
                testConfig();

        FinancialDataProvider provider =
                testProvider(config);

        FinancialDataService service =
                new FinancialDataService(
                        provider
                );

        assertThrows(
                NullPointerException.class,
                () -> new ApplicationContext(
                        config,
                        null,
                        service
                )
        );
    }

    /**
     * Verifies that a null financial-data service is rejected.
     */
    @Test
    void nullFinancialDataServiceShouldFail() {

        ApplicationConfig config =
                testConfig();

        FinancialDataProvider provider =
                testProvider(config);

        assertThrows(
                NullPointerException.class,
                () -> new ApplicationContext(
                        config,
                        provider,
                        null
                )
        );
    }

    /**
     * Creates deterministic application configuration for testing.
     *
     * @return test application configuration
     */
    private ApplicationConfig testConfig() {

        FmpConfig fmpConfig =
                new FmpConfig(
                        FmpConfig.DEFAULT_BASE_URL,
                        "unit-test-key",
                        Duration.ofSeconds(10)
                );

        return new ApplicationConfig(
                fmpConfig,
                TreasuryConfig.defaults(),
                DcfConfig.defaults()
        );
    }

    /**
     * Creates a financial-data provider that uses the test HTTP transport.
     *
     * <p>No live network connection is used.</p>
     *
     * @param config application configuration
     * @return test financial-data provider
     */
    private FinancialDataProvider testProvider(
            ApplicationConfig config) {

        return ProviderFactory.createFmp(
                config,
                new StubHttpTransport(),
                new JsonService()
        );
    }
}