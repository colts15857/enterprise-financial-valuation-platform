package com.portfolio.efvp.api;

import java.net.URI;
import java.time.Duration;

/**
 * Abstraction for HTTP transport used by EFVP API clients.
 *
 * <p>Production code normally uses {@link HttpService}, while tests
 * can provide deterministic in-memory implementations.</p>
 */
public interface HttpTransport {

    /**
     * Performs an HTTP GET request.
     *
     * @param uri request URI
     * @param timeout maximum request duration
     * @return HTTP response data
     */
    HttpResponseData get(
            URI uri,
            Duration timeout);
}