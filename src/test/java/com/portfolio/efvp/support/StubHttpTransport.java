package com.portfolio.efvp.support;

import com.portfolio.efvp.api.HttpResponseData;
import com.portfolio.efvp.api.HttpTransport;

import java.net.URI;
import java.time.Duration;
import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Deterministic HTTP transport used by automated tests.
 *
 * <p>Responses are supplied by the test rather than retrieved
 * from the internet.</p>
 */
public final class StubHttpTransport
        implements HttpTransport {

    private final Deque<HttpResponseData> responses =
            new ArrayDeque<>();

    private URI lastUri;
    private Duration lastTimeout;
    private int requestCount;

    /**
     * Adds a response that will be returned by the next GET request.
     *
     * @param response response to enqueue
     */
    public void enqueue(
            HttpResponseData response) {

        if (response == null) {
            throw new IllegalArgumentException(
                    "Stub response cannot be null."
            );
        }

        responses.addLast(response);
    }

    /**
     * Returns the next configured HTTP response.
     */
    @Override
    public HttpResponseData get(
            URI uri,
            Duration timeout) {

        lastUri = uri;
        lastTimeout = timeout;
        requestCount++;

        if (responses.isEmpty()) {
            throw new IllegalStateException(
                    "No stub HTTP response was configured."
            );
        }

        return responses.removeFirst();
    }

    /**
     * Returns the most recently requested URI.
     *
     * @return last URI
     */
    public URI getLastUri() {
        return lastUri;
    }

    /**
     * Returns the most recently supplied timeout.
     *
     * @return timeout
     */
    public Duration getLastTimeout() {
        return lastTimeout;
    }

    /**
     * Returns how many requests were performed.
     *
     * @return request count
     */
    public int getRequestCount() {
        return requestCount;
    }
}