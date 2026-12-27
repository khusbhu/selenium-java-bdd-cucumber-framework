
package com.automation.unit;

import com.automation.utils.ConfigReader;

import org.testng.Assert;
import org.testng.annotations.Test;

import java.math.BigDecimal;
import java.util.Set;

public class ConfigReaderTest {

    @Test
    public void verifyEnvironment() {

        String environment =
                ConfigReader.getEnvironment();

        Assert.assertTrue(
                Set.of("qa", "uat", "staging")
                        .contains(environment),
                "Unsupported environment");
    }

    @Test
    public void verifyEnvironmentName() {

        Assert.assertEquals(
                ConfigReader.getProperty("environment.name"),
                ConfigReader.getEnvironment().toUpperCase(
                        java.util.Locale.ROOT));
    }

    @Test
    public void verifyBaseUrl() {

        String baseUrl =
                ConfigReader.getProperty("base.url");

        Assert.assertTrue(
                baseUrl.startsWith("https://"),
                "Base URL must use HTTPS");
    }

    @Test
    public void verifyBrowser() {

        String browser =
                ConfigReader.getProperty("browser")
                        .toLowerCase(java.util.Locale.ROOT);

        Assert.assertTrue(
                Set.of("chrome", "firefox", "edge")
                        .contains(browser));
    }

    @Test
    public void verifyExplicitWait() {

        int explicitWait =
                ConfigReader.getIntProperty("explicit.wait");

        Assert.assertTrue(
                explicitWait > 0,
                "Explicit wait must be positive");
    }

    @Test
    public void verifyHeadlessProperty() {

        String value =
                ConfigReader.getProperty("headless");

        boolean actual =
                ConfigReader.getBooleanProperty("headless");

        Assert.assertEquals(
                actual,
                Boolean.parseBoolean(value));
    }

    @Test
    public void verifyTaxRate() {

        BigDecimal taxRate =
                ConfigReader.getDecimalProperty("tax.rate");

        Assert.assertTrue(
                taxRate.compareTo(BigDecimal.ZERO) >= 0);

        Assert.assertTrue(
                taxRate.compareTo(BigDecimal.ONE) <= 0);
    }

    @Test
    public void verifySystemPropertyPriority() {

        String key = "explicit.wait";

        String originalValue =
                System.getProperty(key);

        try {

            System.setProperty(key, "99");

            Assert.assertEquals(
                    ConfigReader.getIntProperty(key),
                    99);

        } finally {

            if (originalValue == null) {

                System.clearProperty(key);

            } else {

                System.setProperty(
                        key, originalValue);
            }
        }
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void verifyMissingProperty() {

        ConfigReader.getProperty(
                "non.existing.test.property");
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void verifyInvalidInteger() {

        ConfigReader.getIntProperty("browser");
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void verifyInvalidBoolean() {

        ConfigReader.getBooleanProperty("browser");
    }
}
