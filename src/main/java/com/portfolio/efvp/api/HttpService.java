package com.portfolio.efvp.api;

import com.portfolio.efvp.exception.ApiException;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Reusable HTTP communication service for EFVP.
 *
 * <p>This class is intentionally unaware of financial-domain concepts.
 * It only handles transport-level concerns.</p>
 */
public final class HttpService implements HttpTransport {

    private static final Logger LOGGER =
            LoggerFactory.getLogger(HttpService.class);

    private final HttpClient httpClient;

    /**
     * Creates an HTTP service using the default EFVP client.
     */
    public HttpService() {
        this(
                HttpClient.newBuilder()
                        .connectTimeout(Duration.ofSeconds(10))
                        .build()
        );
    }

    /**
     * Creates an HTTP service using a supplied client.
     *
     * @param httpClient HTTP client
     */
    public HttpService(HttpClient httpClient) {

        if (httpClient == null) {
            throw new IllegalArgumentException(
                    "HTTP client cannot be null."
            );
        }

        this.httpClient = httpClient;
    }

    /**
     * Performs an HTTPS GET request.
     *
     * @param uri request URI
     * @param timeout request timeout
     * @return simplified response
     */
    @Override
    public HttpResponseData get(
            URI uri,
            Duration timeout) {

        validateRequest(uri, timeout);

        LOGGER.debug(
                "Sending HTTP GET request to host: {}",
                uri.getHost()
        );

        HttpRequest request =
                HttpRequest.newBuilder()
                        .uri(uri)
                        .timeout(timeout)
                        .header(
                                "Accept",
                                "application/json"
                        )
                        .GET()
                        .build();

        try {

            HttpResponse<String> response =
                    httpClient.send(
                            request,
                            HttpResponse.BodyHandlers.ofString()
                    );

            LOGGER.debug(
                    "HTTP response received with status {}",
                    response.statusCode()
            );

            return new HttpResponseData(
                    response.statusCode(),
                    response.body(),
                    response.headers().map()
            );

        } catch (InterruptedException ex) {

            Thread.currentThread().interrupt();

            throw new ApiException(
                    "HTTP request was interrupted.",
                    -1,
                    ex
            );

        } catch (IOException ex) {

            throw new ApiException(
                    "HTTP communication failed.",
                    -1,
                    ex
            );
        }
    }

    private static void validateRequest(
            URI uri,
            Duration timeout) {

        if (uri == null) {
            throw new IllegalArgumentException(
                    "Request URI cannot be null."
            );
        }

        if (timeout == null) {
            throw new IllegalArgumentException(
                    "Request timeout cannot be null."
            );
        }

        if (timeout.isZero() || timeout.isNegative()) {
            throw new IllegalArgumentException(
                    "Request timeout must be greater than zero."
            );
        }

        if (!"https".equalsIgnoreCase(uri.getScheme())) {
            throw new IllegalArgumentException(
                    "External API requests must use HTTPS."
            );
        }
    }
}