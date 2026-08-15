package com.portfolio.efvp.provider;

import com.portfolio.efvp.api.FmpApiClient;
import com.portfolio.efvp.api.JsonService;
import com.portfolio.efvp.api.TreasuryClient;
import com.portfolio.efvp.config.FmpConfig;
import com.portfolio.efvp.config.TreasuryConfig;
import com.portfolio.efvp.exception.ApiResponseException;
import com.portfolio.efvp.model.CashFlowStatement;
import com.portfolio.efvp.model.CompanyProfile;
import com.portfolio.efvp.model.EnterpriseValue;
import com.portfolio.efvp.support.StubHttpTransport;
import com.portfolio.efvp.support.TestHttpResponses;

import java.math.BigDecimal;
import java.time.Duration;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Tests FMP-to-domain-model mapping without network access.
 */
class FmpProviderTest {

    @Test
    void companyProfileShouldMapCorrectly() {

        StubHttpTransport transport =
                new StubHttpTransport();

        transport.enqueue(
                TestHttpResponses.ok(
                        """
                        [
                          {
                            "symbol": "AAPL",
                            "companyName": "Apple Inc.",
                            "price": 210.50,
                            "beta": 1.18
                          }
                        ]
                        """
                )
        );

        CompanyProfile profile =
                provider(transport)
                        .getCompanyProfile(
                                "AAPL"
                        );

        assertEquals(
                "AAPL",
                profile.symbol()
        );

        assertEquals(
                "Apple Inc.",
                profile.companyName()
        );

        assertEquals(
                0,
                profile.currentPrice()
                        .compareTo(
                                new BigDecimal(
                                        "210.50"
                                )
                        )
        );

        assertEquals(
                1.18,
                profile.beta(),
                0.000001
        );
    }

    @Test
    void enterpriseValuesShouldMapCorrectly() {

        StubHttpTransport transport =
                new StubHttpTransport();

        transport.enqueue(
                TestHttpResponses.ok(
                        """
                        [
                          {
                            "numberOfShares": 1000000,
                            "minusCashAndCashEquivalents": 500000,
                            "addTotalDebt": 200000
                          }
                        ]
                        """
                )
        );

        EnterpriseValue value =
                provider(transport)
                        .getEnterpriseValue(
                                "TEST"
                        );

        assertEquals(
                0,
                value.netDebt()
                        .compareTo(
                                new BigDecimal(
                                        "-300000"
                                )
                        )
        );
    }

    @Test
    void cashFlowShouldMapAndCalculateFcf() {

        StubHttpTransport transport =
                new StubHttpTransport();

        transport.enqueue(
                TestHttpResponses.ok(
                        """
                        [
                          {
                            "date": "2026-06-30",
                            "netCashProvidedByOperatingActivities": 1000000,
                            "capitalExpenditure": -250000
                          }
                        ]
                        """
                )
        );

        CashFlowStatement statement =
                provider(transport)
                        .getCashFlowStatement(
                                "TEST"
                        );

        assertEquals(
                0,
                statement.freeCashFlow()
                        .compareTo(
                                new BigDecimal(
                                        "750000"
                                )
                        )
        );
    }

    @Test
    void missingProfilePriceShouldThrowResponseException() {

        StubHttpTransport transport =
                new StubHttpTransport();

        transport.enqueue(
                TestHttpResponses.ok(
                        """
                        [
                          {
                            "symbol": "AAPL",
                            "companyName": "Apple Inc.",
                            "beta": 1.18
                          }
                        ]
                        """
                )
        );

        assertThrows(
                ApiResponseException.class,
                () -> provider(transport)
                        .getCompanyProfile(
                                "AAPL"
                        )
        );
    }

    private FmpProvider provider(
            StubHttpTransport transport) {

        JsonService jsonService =
                new JsonService();

        FmpConfig fmpConfig =
                new FmpConfig(
                        FmpConfig.DEFAULT_BASE_URL,
                        "unit-test-key",
                        Duration.ofSeconds(10)
                );

        FmpApiClient fmpClient =
                new FmpApiClient(
                        transport,
                        jsonService,
                        fmpConfig
                );

        TreasuryClient treasuryClient =
                new TreasuryClient(
                        transport,
                        jsonService,
                        fmpConfig,
                        TreasuryConfig.defaults()
                );

        return new FmpProvider(
                fmpClient,
                treasuryClient
        );
    }
}