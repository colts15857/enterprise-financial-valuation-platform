package com.portfolio.efvp.api;

import com.fasterxml.jackson.databind.JsonNode;
import com.portfolio.efvp.config.FmpConfig;
import com.portfolio.efvp.exception.ApiResponseException;
import com.portfolio.efvp.util.TickerUtils;

import java.net.URI;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Client for retrieving company financial data from
 * Financial Modeling Prep.
 *
 * <p>This client is responsible for FMP-specific request construction,
 * HTTP response validation, and basic payload validation.</p>
 *
 * <p>Provider-specific JSON-to-domain-model mapping is handled by the
 * provider layer rather than this client.</p>
 */
public final class FmpApiClient {

    private static final Logger LOGGER =
            LoggerFactory.getLogger(
                    FmpApiClient.class
            );

    private final HttpTransport httpTransport;
    private final JsonService jsonService;
    private final FmpConfig config;

    /**
     * Creates an FMP API client.
     *
     * @param httpTransport HTTP transport implementation
     * @param jsonService centralized JSON service
     * @param config FMP configuration
     */
    public FmpApiClient(
            HttpTransport httpTransport,
            JsonService jsonService,
            FmpConfig config) {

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

        if (config == null) {
            throw new IllegalArgumentException(
                    "FmpConfig cannot be null."
            );
        }

        this.httpTransport = httpTransport;
        this.jsonService = jsonService;
        this.config = config;
    }

    /**
     * Retrieves the company profile for a ticker.
     *
     * @param ticker stock ticker
     * @return raw FMP JSON payload
     */
    public JsonNode getCompanyProfile(
            String ticker) {

        return getTickerEndpoint(
                FmpEndpoint.PROFILE,
                ticker
        );
    }

    /**
     * Retrieves enterprise-value data for a ticker.
     *
     * @param ticker stock ticker
     * @return raw FMP JSON payload
     */
    public JsonNode getEnterpriseValues(
            String ticker) {

        return getTickerEndpoint(
                FmpEndpoint.ENTERPRISE_VALUES,
                ticker
        );
    }

    /**
     * Retrieves cash-flow statements for a ticker.
     *
     * @param ticker stock ticker
     * @return raw FMP JSON payload
     */
    public JsonNode getCashFlowStatements(
            String ticker) {

        return getTickerEndpoint(
                FmpEndpoint.CASH_FLOW_STATEMENT,
                ticker
        );
    }

    /**
     * Retrieves income statements for a ticker.
     *
     * @param ticker stock ticker
     * @return raw FMP JSON payload
     */
    public JsonNode getIncomeStatements(
            String ticker) {

        return getTickerEndpoint(
                FmpEndpoint.INCOME_STATEMENT,
                ticker
        );
    }

    /**
     * Retrieves balance-sheet statements for a ticker.
     *
     * @param ticker stock ticker
     * @return raw FMP JSON payload
     */
    public JsonNode getBalanceSheetStatements(
            String ticker) {

        return getTickerEndpoint(
                FmpEndpoint.BALANCE_SHEET_STATEMENT,
                ticker
        );
    }

    /**
     * Executes a ticker-based FMP request.
     *
     * @param endpoint FMP endpoint
     * @param ticker stock ticker
     * @return parsed JSON payload
     */
    private JsonNode getTickerEndpoint(
            FmpEndpoint endpoint,
            String ticker) {

        String normalizedTicker =
                TickerUtils.normalize(
                        ticker
                );

        URI uri =
                buildTickerUri(
                        endpoint,
                        normalizedTicker
                );

        /*
         * Do not log the URI because it contains
         * the FMP API key as a query parameter.
         */
        LOGGER.info(
                "Requesting FMP endpoint '{}' for ticker '{}'.",
                endpoint.path(),
                normalizedTicker
        );

        HttpResponseData response =
                httpTransport.get(
                        uri,
                        config.requestTimeout()
                );

        /*
         * Centralized HTTP status handling.
         *
         * Examples:
         * 401/403 -> ApiAuthenticationException
         * 402     -> ApiSubscriptionException
         * 404     -> ApiNotFoundException
         * 429     -> ApiRateLimitException
         * 5xx     -> ApiServerException
         */
        ApiErrorHandler.validate(
                response,
                "FMP endpoint '"
                        + endpoint.path()
                        + "' for ticker '"
                        + normalizedTicker
                        + "'"
        );

        /*
         * JsonService handles malformed JSON and should
         * convert parsing problems into ApiResponseException.
         */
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
     * Builds an FMP ticker request URI.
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

        return URI.create(
                url
        );
    }

    /**
     * Validates the structure of an FMP response payload.
     *
     * @param root parsed JSON payload
     * @param endpoint endpoint requested
     * @param ticker normalized ticker
     */
    private void validatePayload(
            JsonNode root,
            FmpEndpoint endpoint,
            String ticker) {

        if (root == null
                || root.isNull()) {

            throw new ApiResponseException(
                    "FMP returned a null payload for endpoint '"
                            + endpoint.path()
                            + "' and ticker '"
                            + ticker
                            + "'."
            );
        }

        if (!root.isArray()) {

            throw new ApiResponseException(
                    "FMP returned an unexpected payload structure "
                            + "for endpoint '"
                            + endpoint.path()
                            + "' and ticker '"
                            + ticker
                            + "'. Expected a JSON array."
            );
        }

        if (root.isEmpty()) {

            throw new ApiResponseException(
                    "FMP returned no data for endpoint '"
                            + endpoint.path()
                            + "' and ticker '"
                            + ticker
                            + "'."
            );
        }
    }
}