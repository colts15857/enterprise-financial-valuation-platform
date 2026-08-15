package com.portfolio.efvp.api;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.portfolio.efvp.exception.ApiException;
import com.portfolio.efvp.exception.ApiResponseException;

/**
 * Central JSON parsing and mapping service for EFVP.
 *
 * <p>This class owns the application's shared Jackson
 * {@link ObjectMapper} configuration.</p>
 */
public final class JsonService {

    private final ObjectMapper objectMapper;

    /**
     * Creates the default EFVP JSON service.
     */
    public JsonService() {

        this(
                new ObjectMapper()
                        .registerModule(
                                new JavaTimeModule()
                        )
        );
    }

    /**
     * Creates a JSON service using a supplied ObjectMapper.
     *
     * @param objectMapper Jackson object mapper
     */
    public JsonService(
            ObjectMapper objectMapper) {

        if (objectMapper == null) {
            throw new IllegalArgumentException(
                    "ObjectMapper cannot be null."
            );
        }

        this.objectMapper =
                objectMapper;
    }

    /**
     * Parses raw JSON into a Jackson tree.
     *
     * @param json raw JSON
     * @return parsed JsonNode
     */
    public JsonNode readTree(
            String json) {

        validateJsonInput(json);

        try {

            return objectMapper.readTree(json);

        } catch (JsonProcessingException ex) {

            throw new ApiResponseException(
                    "Unable to parse JSON response.",
                    ex
            );
        }
    }

    /**
     * Maps raw JSON to a Java object.
     *
     * @param json raw JSON
     * @param type destination class
     * @param <T> destination type
     * @return mapped object
     */
    public <T> T read(
            String json,
            Class<T> type) {

        validateJsonInput(json);

        if (type == null) {
            throw new IllegalArgumentException(
                    "Destination type cannot be null."
            );
        }

        try {

            return objectMapper.readValue(
                    json,
                    type
            );

        } catch (JsonProcessingException ex) {

            throw new ApiResponseException(
                    "Unable to map JSON response to "
                    + type.getSimpleName()
                    + ".",
                    ex
            );
        }
    }

    /**
     * Converts a Java object to JSON.
     *
     * @param value object to serialize
     * @return JSON string
     */
    public String write(
            Object value) {

        if (value == null) {
            throw new IllegalArgumentException(
                    "Value to serialize cannot be null."
            );
        }

        try {

            return objectMapper
                    .writeValueAsString(value);

        } catch (JsonProcessingException ex) {

            throw new ApiException(
                    "Unable to serialize object to JSON.",
                    -1,
                    ex
            );
        }
    }

    /**
     * Returns the configured mapper.
     *
     * <p>This should be used sparingly. API clients should prefer
     * the service methods instead of manipulating Jackson directly.</p>
     *
     * @return configured ObjectMapper
     */
    public ObjectMapper getObjectMapper() {
        return objectMapper;
    }

    private static void validateJsonInput(
            String json) {

        if (json == null || json.isBlank()) {
            throw new IllegalArgumentException(
                    "JSON input cannot be null or blank."
            );
        }
    }
}