package com.portfolio.efvp.api;

import com.fasterxml.jackson.databind.JsonNode;
import com.portfolio.efvp.api.HttpResponseData;
import com.portfolio.efvp.api.HttpService;
import com.portfolio.efvp.api.JsonService;
import com.portfolio.efvp.config.FmpConfig;
import com.portfolio.efvp.config.TreasuryConfig;
import com.portfolio.efvp.exception.ApiException;
import com.portfolio.efvp.model.TreasuryRate;

import java.math.BigDecimal;
import java.net.URI;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Client responsible for retrieving Treasury-rate data.
 *
 * <p>The current implementation retrieves Treasury data through
 * Financial Modeling Prep, but the responsibility is isolated so
 * the provider can be replaced later.</p>
 */
public final class TreasuryClient {

    private static final Logger LOGGER =
            LoggerFactory.getLogger(TreasuryClient.class);

    private final HttpService httpService;
    private final JsonService jsonService;
    private final FmpConfig fmpConfig;
    private final TreasuryConfig treasuryConfig;

    /**
     * Creates a Treasury client.
     *
     * @param httpService shared HTTP service
     * @param jsonService shared JSON service
     * @param fmpConfig FMP configuration
     * @param treasuryConfig Treasury configuration
     */
    public TreasuryClient(
            HttpService httpService,
            JsonService jsonService,
            FmpConfig fmpConfig,
            TreasuryConfig treasuryConfig) {

        if (httpService == null) {
            throw new IllegalArgumentException(
                    "HttpService cannot be null."
            );
        }

        if (jsonService == null) {
            throw new IllegalArgumentException(
                    "JsonService cannot be null."
            );
        }

        if (fmpConfig == null) {
            throw new IllegalArgumentException(
                    "FmpConfig cannot be null."
            );
        }

        if (treasuryConfig == null) {
            throw new IllegalArgumentException(
                    "TreasuryConfig cannot be null."
            );
        }

        this.httpService = httpService;
        this.jsonService = jsonService;
        this.fmpConfig = fmpConfig;
        this.treasuryConfig = treasuryConfig;
    }

    /**
     * Retrieves the latest available 10-year Treasury rate.
     *
     * @return Treasury rate domain model
     */
    public TreasuryRate getLatestTenYearRate() {

        URI uri =
                buildTreasuryUri();

        LOGGER.info(
                "Requesting latest Treasury rates."
        );

        HttpResponseData response =
                httpService.get(
                        uri,
                        treasuryConfig.requestTimeout()
                );

        validateResponse(response);

        JsonNode root =
                jsonService.readTree(
                        response.body()
                );

        JsonNode latest =
                extractLatestRecord(root);

        return mapTreasuryRate(latest);
    }

    /**
     * Builds the Treasury request URI.
     *
     * @return Treasury request URI
     */
    private URI buildTreasuryUri() {

        String apiKey =
                fmpConfig.requireApiKey();

        String encodedApiKey =
                URLEncoder.encode(
                        apiKey,
                        StandardCharsets.UTF_8
                );

        String url =
                fmpConfig.baseUrl()
                        + treasuryConfig.endpoint()
                        + "?apikey="
                        + encodedApiKey;

        return URI.create(url);
    }

    /**
     * Validates the HTTP response.
     *
     * @param response HTTP response
     */
    private void validateResponse(
            HttpResponseData response) {

        if (response == null) {
            throw new ApiException(
                    "Treasury API returned no HTTP response."
            );
        }

        if (!response.isSuccessful()) {
            throw new ApiException(
                    "Treasury request failed with HTTP status "
                    + response.statusCode()
                    + ".",
                    response.statusCode()
            );
        }
    }

    /**
     * Extracts the latest Treasury record from the payload.
     *
     * @param root parsed JSON payload
     * @return latest Treasury record
     */
    private JsonNode extractLatestRecord(
            JsonNode root) {

        if (root == null || root.isNull()) {
            throw new ApiException(
                    "Treasury API returned a null payload."
            );
        }

        if (!root.isArray()) {
            throw new ApiException(
                    "Treasury API returned an unexpected JSON structure."
            );
        }

        if (root.isEmpty()) {
            throw new ApiException(
                    "Treasury API returned no rate data."
            );
        }

        return root.get(0);
    }

    /**
     * Maps Treasury JSON into the EFVP domain model.
     *
     * @param node Treasury JSON record
     * @return TreasuryRate domain model
     */
    private TreasuryRate mapTreasuryRate(
            JsonNode node) {

        String dateText =
                node.path("date").asText();

        JsonNode yearTenNode =
                node.get("year10");

        if (dateText == null || dateText.isBlank()) {
            throw new ApiException(
                    "Treasury response is missing the date field."
            );
        }

        if (yearTenNode == null || yearTenNode.isNull()) {
            throw new ApiException(
                    "Treasury response is missing the 10-year rate."
            );
        }

        try {

            LocalDate date =
                    LocalDate.parse(dateText);

            BigDecimal percentageRate =
                    yearTenNode.decimalValue();

            /*
             * FMP reports Treasury yields as percentages.
             *
             * Example:
             * 4.687 becomes 0.04687
             */
            BigDecimal decimalRate =
                    percentageRate.movePointLeft(2);

            return new TreasuryRate(
                    date,
                    decimalRate
            );

        } catch (RuntimeException ex) {

            throw new ApiException(
                    "Unable to map Treasury response.",
                    -1,
                    ex
            );
        }
    }
}