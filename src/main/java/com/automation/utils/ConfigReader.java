package com.automation.utils;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.util.Locale;
import java.util.Properties;
import java.util.Set;

public final class ConfigReader {

    private static final Logger logger =
            LogManager.getLogger(ConfigReader.class);

    private static final Properties COMMON_PROPERTIES =
            loadProperties("config/config.properties");

    private static final Set<String> SUPPORTED_ENVIRONMENTS =
            Set.of("qa", "uat", "staging");

    private static final String ENVIRONMENT =
            resolveEnvironment();

    private static final Properties ENV_PROPERTIES =
            loadProperties(
                    "config/" + ENVIRONMENT + ".properties");

    private ConfigReader() {
    }

    private static Properties loadProperties(
            String filePath) {

        Properties properties = new Properties();

        try (InputStream inputStream =
                     ConfigReader.class
                             .getClassLoader()
                             .getResourceAsStream(filePath)) {

            if (inputStream == null) {

                throw new IllegalStateException(
                        "Configuration file not found: "
                                + filePath);
            }

            properties.load(inputStream);

            logger.info(
                    "Configuration loaded: {}", filePath);

            return properties;

        } catch (IOException e) {

            throw new IllegalStateException(
                    "Unable to load configuration: "
                            + filePath, e);
        }
    }

    private static String resolveEnvironment() {

        String environment = System.getProperty("env");

        if (environment == null || environment.isBlank()) {

            environment = System.getenv("ENV");
        }

        if (environment == null || environment.isBlank()) {

            environment = COMMON_PROPERTIES
                    .getProperty("env", "qa");
        }

        environment = environment.trim()
                .toLowerCase(Locale.ROOT);

        if (!SUPPORTED_ENVIRONMENTS.contains(environment)) {

            throw new IllegalArgumentException(
                    "Unsupported environment: "
                            + environment);
        }

        return environment;
    }

    public static String getEnvironment() {

        return ENVIRONMENT;
    }

    public static String getProperty(String key) {

        if (key == null || key.isBlank()) {

            throw new IllegalArgumentException(
                    "Configuration key cannot be empty");
        }

        // Keep environment selection consistent
        if ("env".equals(key)) {

            return ENVIRONMENT;
        }

        // Priority 1: Java system property
        String value = System.getProperty(key);

        // Priority 2: OS environment variable
        if (value == null) {

            String environmentKey = key
                    .replace('.', '_')
                    .replace('-', '_')
                    .toUpperCase(Locale.ROOT);

            value = System.getenv(environmentKey);
        }

        // Priority 3: Environment properties
        if (value == null) {

            value = ENV_PROPERTIES.getProperty(key);
        }

        // Priority 4: Common properties
        if (value == null) {

            value = COMMON_PROPERTIES.getProperty(key);
        }

        if (value == null) {

            throw new IllegalArgumentException(
                    "Configuration property not found: "
                            + key);
        }

        return value.trim();
    }

    public static int getIntProperty(String key) {

        String value = getProperty(key);

        try {

            return Integer.parseInt(value);

        } catch (NumberFormatException e) {

            throw new IllegalArgumentException(
                    "Invalid integer property: " + key, e);
        }
    }

    public static boolean getBooleanProperty(String key) {

        String value = getProperty(key);

        if (!"true".equalsIgnoreCase(value)
                && !"false".equalsIgnoreCase(value)) {

            throw new IllegalArgumentException(
                    "Invalid boolean property: " + key);
        }

        return Boolean.parseBoolean(value);
    }

    public static BigDecimal getDecimalProperty(String key) {

        try {

            return new BigDecimal(getProperty(key));

        } catch (NumberFormatException e) {

            throw new IllegalArgumentException(
                    "Invalid decimal property: " + key, e);
        }
    }
}
