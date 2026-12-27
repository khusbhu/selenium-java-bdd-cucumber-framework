package com.automation.utils;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class FrameUtils {

    private static final Logger logger =
            LogManager.getLogger(FrameUtils.class);

    private final WebDriver driver;
    private final WebDriverWait wait;

    public FrameUtils(WebDriver driver) {

        this.driver = driver;

        this.wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(
                        ConfigReader.getIntProperty(
                                "explicit.wait")));
    }

    public void switchToFrame(By locator) {

        logger.info("Switching to frame: {}", locator);

        wait.until(
                ExpectedConditions
                        .frameToBeAvailableAndSwitchToIt(
                                locator));
    }

    public void switchToFrame(String nameOrId) {

        logger.info("Switching to frame: {}", nameOrId);

        wait.until(
                ExpectedConditions
                        .frameToBeAvailableAndSwitchToIt(
                                nameOrId));
    }

    public void switchToFrame(int index) {

        logger.info("Switching to frame index: {}", index);

        wait.until(
                ExpectedConditions
                        .frameToBeAvailableAndSwitchToIt(
                                index));
    }

    public void switchToNestedFrames(
            By... frameLocators) {

        for (By locator : frameLocators) {

            switchToFrame(locator);
        }
    }

    public void switchToParentFrame() {

        logger.debug("Switching to parent frame");

        driver.switchTo().parentFrame();
    }

    public void switchToDefaultContent() {

        logger.debug("Switching to main document");

        driver.switchTo().defaultContent();
    }

    public int getFrameCount() {

        return driver.findElements(
                By.cssSelector("iframe, frame")).size();
    }
}
