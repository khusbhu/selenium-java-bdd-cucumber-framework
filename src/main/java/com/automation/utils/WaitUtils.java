
package com.automation.utils;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.Alert;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class WaitUtils {

    private final WebDriverWait wait;

    public WaitUtils(WebDriver driver) {

        int timeout = ConfigReader.getIntProperty(
                "explicit.wait");

        wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(timeout));
    }

    public WebElement waitForVisibility(By locator) {

        return wait.until(
                ExpectedConditions
                        .visibilityOfElementLocated(locator));
    }

    public WebElement waitForClickable(By locator) {

        return wait.until(
                ExpectedConditions
                        .elementToBeClickable(locator));
    }

    public WebElement waitForPresence(By locator) {

        return wait.until(
                ExpectedConditions
                        .presenceOfElementLocated(locator));
    }

    public List<WebElement> waitForAllVisible(
            By locator) {

        return wait.until(
                ExpectedConditions
                        .visibilityOfAllElementsLocatedBy(
                                locator));
    }

    public boolean waitForInvisibility(By locator) {

        return wait.until(
                ExpectedConditions
                        .invisibilityOfElementLocated(locator));
    }

    public boolean waitForText(
            By locator, String text) {

        return wait.until(
                ExpectedConditions
                        .textToBePresentInElementLocated(
                                locator, text));
    }

    public boolean waitForTitle(String title) {

        return wait.until(
                ExpectedConditions.titleIs(title));
    }

    public boolean waitForUrlContains(String text) {

        return wait.until(
                ExpectedConditions.urlContains(text));
    }

    public Alert waitForAlert() {

        return wait.until(
                ExpectedConditions.alertIsPresent());
    }

}
