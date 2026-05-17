package com.adminpanel.utils;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Map;

public final class JsonDataReader {
    private static final ObjectMapper MAPPER = new ObjectMapper();

    private JsonDataReader() {
    }

    public static List<Map<String, Object>> readList(String resourceName) {
        try (InputStream inputStream = resource(resourceName)) {
            return MAPPER.readValue(inputStream, new TypeReference<>() {
            });
        } catch (IOException exception) {
            throw new IllegalStateException("Unable to read JSON list: " + resourceName, exception);
        }
    }

    public static JsonNode readTree(String resourceName) {
        try (InputStream inputStream = resource(resourceName)) {
            return MAPPER.readTree(inputStream);
        } catch (IOException exception) {
            throw new IllegalStateException("Unable to read JSON tree: " + resourceName, exception);
        }
    }

    private static InputStream resource(String resourceName) {
        InputStream inputStream = JsonDataReader.class.getClassLoader().getResourceAsStream(resourceName);
        if (inputStream == null) {
            throw new IllegalArgumentException("Resource not found: " + resourceName);
        }
        return inputStream;
    }
}
