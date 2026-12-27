package com.automation.pages;

import com.automation.utils.ConfigReader;
import com.automation.utils.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import java.util.List;

import java.time.Duration;

public abstract class BasePage {

    protected final WebDriver driver;
    protected final WebDriverWait wait;
    protected final WaitUtils waitUtils;

    private static final Logger logger =
            LogManager.getLogger(BasePage.class);

    public BasePage(WebDriver driver) {

        this.driver = driver;
        this.waitUtils = new WaitUtils(driver);
        this.wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(
                        ConfigReader.getIntProperty(
                                "explicit.wait")));
    }

    protected WebElement waitForVisibility(By locator) {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        locator));
    }

    protected WebElement waitForClickable(By locator) {

        return wait.until(
                ExpectedConditions.elementToBeClickable(
                        locator));
    }

    protected void click(By locator) {
        logger.debug(
                "Clicking element: {}",
                locator);
        waitUtils.waitForClickable(locator).click();
    }

    protected void enterText(
            By locator, String text) {

        logger.debug(
                "Entering text into element: {}",
                locator);

        WebElement element =
                waitUtils.waitForVisibility(locator);

        element.clear();

        element.sendKeys(text);
    }


    protected void type(By locator, String text) {

        WebElement element = waitForVisibility(locator);

        element.clear();

        element.sendKeys(text);
    }

    protected String getText(By locator) {
        logger.debug(
                "Retrieving text from element: {}",
                locator);
        return waitUtils
                .waitForVisibility(locator)
                .getText();
    }

    protected String getAttribute(
            By locator, String attributeName) {

        return waitForVisibility(locator)
                .getAttribute(attributeName);
    }

    protected void navigateTo(String url) {

        driver.get(url);
    }

    protected String getCurrentUrl() {

        return driver.getCurrentUrl();
    }

    protected String getPageTitle() {

        return driver.getTitle();
    }

    protected List<WebElement> getElements(
            By locator) {
        logger.debug(
                "Retrieving elements: {}",
                locator);

        return waitUtils.waitForAllVisible(locator);
    }
}
