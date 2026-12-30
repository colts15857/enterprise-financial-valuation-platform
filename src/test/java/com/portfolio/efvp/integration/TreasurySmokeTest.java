package com.portfolio.efvp.integration;

import com.portfolio.efvp.api.HttpService;
import com.portfolio.efvp.api.JsonService;
import com.portfolio.efvp.api.TreasuryClient;
import com.portfolio.efvp.config.FmpConfig;
import com.portfolio.efvp.config.TreasuryConfig;
import com.portfolio.efvp.model.TreasuryRate;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;



/**
 * Manual live Treasury integration test.
 */

/*
 *Flag to turn Manual Treasury API debugging on.
**/
@Disabled("Manual live Treasury API test")
        
        
class TreasurySmokeTest {

    @Test
    void liveTenYearTreasuryRequestShouldSucceed() {

        TreasuryClient client =
                new TreasuryClient(
                        new HttpService(),
                        new JsonService(),
                        FmpConfig.load(),
                        TreasuryConfig.defaults()
                );

        TreasuryRate rate =
                client.getLatestTenYearRate();

        assertNotNull(rate);

        System.out.println(
                "Treasury date: "
                + rate.date()
        );

        System.out.println(
                "10-year rate: "
                + rate.tenYearRate()
        );
    }
}