package com.portfolio.efvp.api;

import java.util.List;
import java.util.Map;

/**
 * Simplified HTTP response used by EFVP.
 *
 * @param statusCode HTTP response status code
 * @param body response body
 * @param headers response headers
 */
public record HttpResponseData(
        int statusCode,
        String body,
        Map<String, List<String>> headers) {

    /**
     * Returns whether the response has a successful 2xx status code.
     *
     * @return true for status codes 200 through 299
     */
    public boolean isSuccessful() {
        return statusCode >= 200 && statusCode < 300;
    }
}