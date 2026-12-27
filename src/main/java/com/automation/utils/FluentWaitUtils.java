
package com.automation.utils;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.StaleElementReferenceException;

import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;

import java.time.Duration;

public class FluentWaitUtils {

    private final WebDriver driver;

    public FluentWaitUtils(WebDriver driver) {

        this.driver = driver;
    }

    private Wait<WebDriver> createWait(
            int timeoutSeconds,
            int pollingMillis) {

        return new FluentWait<>(driver)
                .withTimeout(
                        Duration.ofSeconds(timeoutSeconds))
                .pollingEvery(
                        Duration.ofMillis(pollingMillis))
                .ignoring(
                        NoSuchElementException.class)
                .ignoring(
                        StaleElementReferenceException.class);
    }

    public WebElement waitForVisibleElement(
            By locator,
            int timeoutSeconds,
            int pollingMillis) {

        return createWait(
                timeoutSeconds,
                pollingMillis)
                .until(webDriver -> {

                    WebElement element =
                            webDriver.findElement(locator);

                    return element.isDisplayed()
                            ? element
                            : null;
                });
    }

    public String waitForNonEmptyText(
            By locator,
            int timeoutSeconds,
            int pollingMillis) {

        return createWait(
                timeoutSeconds,
                pollingMillis)
                .until(webDriver -> {

                    WebElement element =
                            webDriver.findElement(locator);

                    if (!element.isDisplayed()) {

                        return null;
                    }

                    String text =
                            element.getText().trim();

                    return text.isEmpty()
                            ? null
                            : text;
                });
    }

    public boolean waitForExactText(
            By locator,
            String expectedText,
            int timeoutSeconds,
            int pollingMillis) {

        return createWait(
                timeoutSeconds,
                pollingMillis)
                .until(webDriver -> {

                    WebElement element =
                            webDriver.findElement(locator);

                    return element.isDisplayed()
                            && expectedText.equals(
                            element.getText());
                });
    }

    public String getFreshElementText(By locator) {

        int timeout =
                ConfigReader.getIntProperty(
                        "explicit.wait");

        return createWait(timeout, 500)
                .until(webDriver -> {

                    WebElement element =
                            webDriver.findElement(locator);

                    return element.isDisplayed()
                            ? element.getText()
                            : null;
                });
    }
}
