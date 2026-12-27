package com.automation.utils;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class ActionsUtils {

    private static final Logger logger =
            LogManager.getLogger(ActionsUtils.class);

    private final WebDriver driver;
    private final WaitUtils waitUtils;

    public ActionsUtils(WebDriver driver) {

        this.driver = driver;
        this.waitUtils = new WaitUtils(driver);
    }

    public void hover(By locator) {

        logger.debug("Hovering over: {}", locator);

        WebElement element =
                waitUtils.waitForVisibility(locator);

        new Actions(driver)
                .moveToElement(element)
                .perform();
    }

    public void doubleClick(By locator) {

        logger.debug("Double-clicking: {}", locator);

        new Actions(driver)
                .doubleClick(
                        waitUtils.waitForClickable(locator))
                .perform();
    }

    public void rightClick(By locator) {

        logger.debug("Right-clicking: {}", locator);

        new Actions(driver)
                .contextClick(
                        waitUtils.waitForVisibility(locator))
                .perform();
    }

    public void dragAndDrop(
            By sourceLocator,
            By targetLocator) {

        logger.info("Dragging {} to {}",
                sourceLocator, targetLocator);

        WebElement source =
                waitUtils.waitForVisibility(sourceLocator);

        WebElement target =
                waitUtils.waitForVisibility(targetLocator);

        new Actions(driver)
                .dragAndDrop(source, target)
                .perform();
    }

    public void dragAndDropByOffset(
            By locator,
            int xOffset,
            int yOffset) {

        new Actions(driver)
                .dragAndDropBy(
                        waitUtils.waitForVisibility(locator),
                        xOffset,
                        yOffset)
                .perform();
    }

    public void scrollToElement(By locator) {

        new Actions(driver)
                .scrollToElement(
                        waitUtils.waitForPresence(locator))
                .perform();
    }

    public void scrollByAmount(
            int xAmount,
            int yAmount) {

        new Actions(driver)
                .scrollByAmount(xAmount, yAmount)
                .perform();
    }

    public void pressKey(Keys key) {

        new Actions(driver)
                .sendKeys(key)
                .perform();
    }

    public void selectAll(By locator) {

        new Actions(driver)
                .click(waitUtils.waitForClickable(locator))
                .keyDown(Keys.CONTROL)
                .sendKeys("a")
                .keyUp(Keys.CONTROL)
                .perform();
    }

    public void replaceText(
            By locator,
            String text) {

        new Actions(driver)
                .click(waitUtils.waitForClickable(locator))
                .keyDown(Keys.CONTROL)
                .sendKeys("a")
                .keyUp(Keys.CONTROL)
                .sendKeys(text)
                .perform();
    }
}
