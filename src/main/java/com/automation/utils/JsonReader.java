package com.automation.utils;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.IOException;
import java.io.InputStream;

public final class JsonReader {

    private static final Logger logger =
            LogManager.getLogger(JsonReader.class);

    private static final ObjectMapper mapper =
            new ObjectMapper();

    private JsonReader() {

        // Prevent instantiation
    }

    public static <T> T readJson(
            String filePath,
            Class<T> targetClass) {

        logger.info(
                "Reading JSON resource: {}", filePath);

        try (InputStream inputStream =
                     openResource(filePath)) {

            return mapper.readValue(
                    inputStream,
                    targetClass);

        } catch (IOException e) {

            throw new IllegalStateException(
                    "Unable to read JSON file: "
                            + filePath,
                    e);
        }
    }

    public static <T> T readJsonByKey(
            String filePath,
            String key,
            Class<T> targetClass) {

        logger.info(
                "Reading JSON resource: {} | Key: {}",
                filePath, key);

        try (InputStream inputStream =
                     openResource(filePath)) {

            JsonNode rootNode =
                    mapper.readTree(inputStream);

            JsonNode dataNode =
                    rootNode.get(key);

            if (dataNode == null
                    || dataNode.isNull()) {

                throw new IllegalArgumentException(
                        "JSON key not found: " + key);
            }

            return mapper.treeToValue(
                    dataNode,
                    targetClass);

        } catch (IOException e) {

            throw new IllegalStateException(
                    "Unable to read JSON data: "
                            + filePath,
                    e);
        }
    }

    private static InputStream openResource(
            String filePath) {

        InputStream inputStream =
                JsonReader.class
                        .getClassLoader()
                        .getResourceAsStream(filePath);

        if (inputStream == null) {

            throw new IllegalArgumentException(
                    "JSON resource not found: "
                            + filePath);
        }

        return inputStream;
    }
}
