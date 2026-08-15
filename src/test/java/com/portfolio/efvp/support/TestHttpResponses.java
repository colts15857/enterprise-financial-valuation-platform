package com.portfolio.efvp.support;

import com.portfolio.efvp.api.HttpResponseData;

import java.util.Map;

/**
 * Factory methods for HTTP responses used in tests.
 */
public final class TestHttpResponses {

    private TestHttpResponses() {
    }

    /**
     * Creates an HTTP response.
     *
     * @param status status code
     * @param body response body
     * @return test response
     */
    public static HttpResponseData response(
            int status,
            String body) {

        return new HttpResponseData(
                status,
                body,
                Map.of()
        );
    }

    /**
     * Creates a successful JSON response.
     * @param body
     * @return response
     */
    public static HttpResponseData ok(
            String body) {

        return response(
                200,
                body
        );
    }
}