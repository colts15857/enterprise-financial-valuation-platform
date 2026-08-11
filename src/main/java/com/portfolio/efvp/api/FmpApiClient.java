package com.portfolio.efvp.api;

import com.fasterxml.jackson.databind.JsonNode;
import com.portfolio.efvp.config.FmpConfig;
import com.portfolio.efvp.exception.ApiException;
import com.portfolio.efvp.util.TickerUtils;

import java.net.URI;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Client for Financial Modeling Prep (FMP) stable API endpoints.
 *
 * <p>This class is responsible for FMP-specific request construction,
 * request execution, and basic response validation.</p>
 *
 * <p>It intentionally returns provider JSON rather than EFVP domain
 * objects. Mapping provider data into domain models is handled by a
 * separate layer.</p>
 */
public final class FmpApiClient {

    private static final Logger LOGGER =
            LoggerFactory.getLogger(FmpApiClient.class);

    private final HttpService httpService;
    private final JsonService jsonService;
    private final FmpConfig config;

    /**
     * Creates an FMP client.
     *
     * @param httpService shared EFVP HTTP service
     * @param jsonService shared EFVP JSON service
     * @param config FMP configuration
     */
    public FmpApiClient(
            HttpService httpService,
            JsonService jsonService,
            FmpConfig config) {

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

        if (config == null) {
            throw new IllegalArgumentException(
                    "FmpConfig cannot be null."
            );
        }

        this.httpService = httpService;
        this.jsonService = jsonService;
        this.config = config;
    }

    /**
     * Retrieves company-profile data.
     *
     * @param ticker stock ticker
     * @return FMP profile JSON
     */
    public JsonNode getCompanyProfile(String ticker) {

        return getTickerEndpoint(
                FmpEndpoint.PROFILE,
                ticker
        );
    }

    /**
     * Retrieves enterprise-value data.
     *
     * @param ticker stock ticker
     * @return FMP enterprise-value JSON
     */
    public JsonNode getEnterpriseValues(String ticker) {

        return getTickerEndpoint(
                FmpEndpoint.ENTERPRISE_VALUES,
                ticker
        );
    }

    /**
     * Retrieves cash-flow statements.
     *
     * @param ticker stock ticker
     * @return FMP cash-flow statement JSON
     */
    public JsonNode getCashFlowStatements(String ticker) {

        return getTickerEndpoint(
                FmpEndpoint.CASH_FLOW_STATEMENT,
                ticker
        );
    }

    /**
     * Retrieves income statements.
     *
     * @param ticker stock ticker
     * @return FMP income-statement JSON
     */
    public JsonNode getIncomeStatements(String ticker) {

        return getTickerEndpoint(
                FmpEndpoint.INCOME_STATEMENT,
                ticker
        );
    }

    /**
     * Retrieves balance-sheet statements.
     *
     * @param ticker stock ticker
     * @return FMP balance-sheet JSON
     */
    public JsonNode getBalanceSheetStatements(String ticker) {

        return getTickerEndpoint(
                FmpEndpoint.BALANCE_SHEET_STATEMENT,
                ticker
        );
    }

    /**
     * Executes a ticker-specific FMP request.
     *
     * @param endpoint FMP endpoint
     * @param ticker stock ticker
     * @return parsed JSON response
     */
    private JsonNode getTickerEndpoint(
            FmpEndpoint endpoint,
            String ticker) {

        String normalizedTicker =
                TickerUtils.normalize(ticker);

        URI uri =
                buildTickerUri(
                        endpoint,
                        normalizedTicker
                );

        /*
         * Never log the complete URI because it contains
         * the FMP API key.
         */
        LOGGER.info(
                "Requesting FMP endpoint '{}' for ticker '{}'.",
                endpoint.path(),
                normalizedTicker
        );

        HttpResponseData response =
                httpService.get(
                        uri,
                        config.requestTimeout()
                );

        validateResponse(
                response,
                endpoint,
                normalizedTicker
        );

        JsonNode root =
                jsonService.readTree(
                        response.body()
                );

        validatePayload(
                root,
                endpoint,
                normalizedTicker
        );

        return root;
    }

    /**
     * Builds the URI for a ticker-specific FMP endpoint.
     *
     * <p>The resulting URI contains the API key and therefore must
     * never be written to application logs.</p>
     *
     * @param endpoint FMP endpoint
     * @param ticker normalized ticker
     * @return request URI
     */
    private URI buildTickerUri(
            FmpEndpoint endpoint,
            String ticker) {

        String apiKey =
                config.requireApiKey();

        String encodedTicker =
                URLEncoder.encode(
                        ticker,
                        StandardCharsets.UTF_8
                );

        String encodedApiKey =
                URLEncoder.encode(
                        apiKey,
                        StandardCharsets.UTF_8
                );

        String url =
                config.baseUrl()
                        + endpoint.path()
                        + "?symbol="
                        + encodedTicker
                        + "&apikey="
                        + encodedApiKey;

        return URI.create(url);
    }

    /**
     * Validates the HTTP status returned by FMP.
     *
     * @param response HTTP response
     * @param endpoint requested endpoint
     * @param ticker requested ticker
     */
    private void validateResponse(
            HttpResponseData response,
            FmpEndpoint endpoint,
            String ticker) {

        if (response == null) {
            throw new ApiException(
                    "FMP returned no HTTP response for endpoint '"
                    + endpoint.path()
                    + "' and ticker '"
                    + ticker
                    + "'."
            );
        }

        if (response.isSuccessful()) {
            return;
        }

        throw new ApiException(
                "FMP request failed for endpoint '"
                + endpoint.path()
                + "' and ticker '"
                + ticker
                + "' with HTTP status "
                + response.statusCode()
                + ".",
                response.statusCode()
        );
    }

    /**
     * Validates the JSON payload returned by FMP.
     *
     * @param root parsed JSON
     * @param endpoint requested endpoint
     * @param ticker requested ticker
     */
    private void validatePayload(
            JsonNode root,
            FmpEndpoint endpoint,
            String ticker) {

        if (root == null || root.isNull()) {

            throw new ApiException(
                    "FMP returned a null payload for endpoint '"
                    + endpoint.path()
                    + "' and ticker '"
                    + ticker
                    + "'."
            );
        }

        if (root.isArray() && root.isEmpty()) {

            throw new ApiException(
                    "FMP returned no data for endpoint '"
                    + endpoint.path()
                    + "' and ticker '"
                    + ticker
                    + "'."
            );
        }
    }
}