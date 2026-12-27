package com.automation.utils;

import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.NoSuchShadowRootException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.DetachedShadowRootException;

import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ShadowDomUtils {

    private final WebDriverWait wait;

    public ShadowDomUtils(WebDriver driver) {

        this.wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(
                        ConfigReader.getIntProperty(
                                "explicit.wait")));

        wait.ignoring(
                NoSuchElementException.class);

        wait.ignoring(
                NoSuchShadowRootException.class);

        wait.ignoring(
                StaleElementReferenceException.class);

        wait.ignoring(
                DetachedShadowRootException.class);
    }

    public WebElement findShadowElement(
            By hostLocator,
            By elementLocator) {

        return wait.until(driver -> {

            WebElement host =
                    driver.findElement(hostLocator);

            SearchContext shadowRoot =
                    host.getShadowRoot();

            return shadowRoot.findElement(
                    elementLocator);
        });
    }

    public WebElement findNestedShadowElement(
            By elementLocator,
            By... hostLocators) {

        if (hostLocators.length == 0) {

            throw new IllegalArgumentException(
                    "At least one shadow host is required");
        }

        return wait.until(driver -> {

            SearchContext context = driver;

            for (By hostLocator : hostLocators) {

                WebElement host =
                        context.findElement(hostLocator);

                context = host.getShadowRoot();
            }

            return context.findElement(
                    elementLocator);
        });
    }

    public String getShadowElementText(
            By hostLocator,
            By elementLocator) {

        return findShadowElement(
                hostLocator,
                elementLocator).getText();
    }

    public void clickShadowElement(
            By hostLocator,
            By elementLocator) {

        WebElement element =
                wait.until(driver -> {

                    WebElement target =
                            driver.findElement(hostLocator)
                                    .getShadowRoot()
                                    .findElement(elementLocator);

                    return target.isDisplayed()
                            && target.isEnabled()
                            ? target
                            : null;
                });

        element.click();
    }
}
