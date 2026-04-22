package com.shopease.utils;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.InputStream;

public class TestDataLoader {

    private static final Logger log = LogManager.getLogger(TestDataLoader.class);
    private static final String DATA_FILE = "/testdata/testdata.json";
    private static JsonNode root;

    static {
        try (InputStream is = TestDataLoader.class.getResourceAsStream(DATA_FILE)) {
            if (is == null) throw new RuntimeException("Test data file not found: " + DATA_FILE);
            root = new ObjectMapper().readTree(is);
            log.info("Test data loaded from {}", DATA_FILE);
        } catch (Exception e) {
            throw new RuntimeException("Failed to load test data", e);
        }
    }

    private TestDataLoader() {}

    public static JsonNode get(String... path) {
        JsonNode node = root;
        for (String key : path) {
            node = node.path(key);
        }
        return node;
    }

    public static String getString(String... path) {
        return get(path).asText();
    }

    public static int getInt(String... path) {
        return get(path).asInt();
    }

    public static boolean getBoolean(String... path) {
        return get(path).asBoolean();
    }
}
