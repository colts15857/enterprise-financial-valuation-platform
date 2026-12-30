package com.portfolio.efvp.integration;

import com.fasterxml.jackson.databind.JsonNode;
import com.portfolio.efvp.api.FmpApiClient;
import com.portfolio.efvp.api.HttpService;
import com.portfolio.efvp.api.JsonService;
import com.portfolio.efvp.config.FmpConfig;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import org.junit.jupiter.api.Disabled;

/**
 * Live integration smoke test for Financial Modeling Prep.
 *
 * <p>This test contacts the real FMP API and requires a valid
 * FMP_API_KEY environment variable.</p>
 */

/*
*Flag to turn debugging on and off.
*/
@Disabled("Manual live FMP provider test")


class FmpSmokeTest {

    @Test
    void liveCompanyProfileRequestShouldSucceed() {

        FmpConfig config =
                FmpConfig.load();

        System.out.println(
                "FMP API configured: "
                + config.hasApiKey()
        );

        FmpApiClient client =
                new FmpApiClient(
                        new HttpService(),
                        new JsonService(),
                        config
                );

        JsonNode profile =
                client.getCompanyProfile("AAPL");

        assertNotNull(profile);

        if (profile.isArray()) {
            assertFalse(profile.isEmpty());
        }

        System.out.println(
                "Live FMP request succeeded for AAPL."
        );

        System.out.println(
                profile.toPrettyString()
        );
    }
}