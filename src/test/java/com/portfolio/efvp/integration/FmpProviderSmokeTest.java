package com.portfolio.efvp.integration;

import com.portfolio.efvp.api.FmpApiClient;
import com.portfolio.efvp.api.HttpService;
import com.portfolio.efvp.api.JsonService;
import com.portfolio.efvp.api.TreasuryClient;
import com.portfolio.efvp.config.FmpConfig;
import com.portfolio.efvp.config.TreasuryConfig;
import com.portfolio.efvp.model.CompanyProfile;
import com.portfolio.efvp.provider.FinancialDataProvider;
import com.portfolio.efvp.provider.FmpProvider;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;



/*
*Flag to turn debugging on and off.
*/
@Disabled("Manual live FMP provider test")
        
/**
 * Manual live provider integration test.
 */
class FmpProviderSmokeTest {

    @Test
    void liveCompanyProfileShouldMapToDomainModel() {

        FmpConfig fmpConfig =
                FmpConfig.load();

        HttpService httpService =
                new HttpService();

        JsonService jsonService =
                new JsonService();

        FmpApiClient fmpApiClient =
                new FmpApiClient(
                        httpService,
                        jsonService,
                        fmpConfig
                );

        TreasuryClient treasuryClient =
                new TreasuryClient(
                        httpService,
                        jsonService,
                        fmpConfig,
                        TreasuryConfig.defaults()
                );

        FinancialDataProvider provider =
                new FmpProvider(
                        fmpApiClient,
                        treasuryClient
                );

        CompanyProfile profile =
                provider.getCompanyProfile(
                        "AAPL"
                );

        assertNotNull(profile);

        assertEquals(
                "AAPL",
                profile.symbol()
        );

        System.out.println(profile);
    }
}