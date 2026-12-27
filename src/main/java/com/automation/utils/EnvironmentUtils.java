
package com.automation.utils;

public final class EnvironmentUtils {

    private EnvironmentUtils() {
    }

    public static String getRequiredVariable(
            String variableName) {

        String value = System.getenv(variableName);

        if (value == null || value.isBlank()) {

            throw new IllegalStateException(
                    "Required environment variable is missing: "
                            + variableName);
        }

        return value;
    }

    public static String getOptionalVariable(
            String variableName,
            String defaultValue) {

        String value = System.getenv(variableName);

        if (value == null || value.isBlank()) {

            return defaultValue;
        }

        return value;
    }

    public static boolean isVariableAvailable(
            String variableName) {

        String value = System.getenv(variableName);

        return value != null && !value.isBlank();
    }
}
