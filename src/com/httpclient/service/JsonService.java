package com.httpclient.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

/**
 * Service class for JSON parsing and formatting using Jackson.
 * Configured with custom formatting and field handling.
 */
public class JsonService {
    private final ObjectMapper objectMapper;

    public JsonService() {
        this.objectMapper = new ObjectMapper();
        configureObjectMapper();
    }

    /**
     * Configures the ObjectMapper with custom settings.
     * - Enables pretty printing
     * - Registers JavaTimeModule for date/time handling
     * - Configures custom date formats as specified in models
     */
    private void configureObjectMapper() {
        // Enable pretty printing
        objectMapper.enable(SerializationFeature.INDENT_OUTPUT);

        // Register JavaTimeModule for LocalDateTime support
        objectMapper.registerModule(new JavaTimeModule());

        // Disable writing dates as timestamps (use string format instead)
        objectMapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
    }

    /**
     * Pretty prints a JSON string.
     *
     * @param json the JSON string to format
     * @return formatted JSON string
     */
    public String prettyPrint(String json) {
        try {
            Object jsonObject = objectMapper.readValue(json, Object.class);
            return objectMapper.writerWithDefaultPrettyPrinter().writeValueAsString(jsonObject);
        } catch (Exception e) {
            // If parsing fails, return original string
            return json;
        }
    }

    /**
     * Converts a JSON string to an object of the specified type.
     *
     * @param json the JSON string
     * @param valueType the class type to convert to
     * @param <T> the type parameter
     * @return the deserialized object
     * @throws Exception if parsing fails
     */
    public <T> T fromJson(String json, Class<T> valueType) throws Exception {
        return objectMapper.readValue(json, valueType);
    }

    /**
     * Converts an object to a JSON string.
     *
     * @param object the object to serialize
     * @return JSON string representation
     * @throws Exception if serialization fails
     */
    public String toJson(Object object) throws Exception {
        return objectMapper.writeValueAsString(object);
    }

    /**
     * Gets the configured ObjectMapper instance.
     *
     * @return the ObjectMapper instance
     */
    public ObjectMapper getObjectMapper() {
        return objectMapper;
    }
}
