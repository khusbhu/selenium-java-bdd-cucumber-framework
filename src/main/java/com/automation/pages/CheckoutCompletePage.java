
package com.automation.pages;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutCompletePage extends BasePage {

    private static final Logger logger =
            LogManager.getLogger(
                    CheckoutCompletePage.class);

    // Locators

    private final By pageTitle =
            By.className("title");

    private final By confirmationHeader =
            By.className("complete-header");

    private final By confirmationText =
            By.className("complete-text");

    private final By backHomeButton =
            By.id("back-to-products");

    // Constructor

    public CheckoutCompletePage(WebDriver driver) {

        super(driver);
    }

    // Page synchronization

    public void waitForCompletePageToLoad() {

        waitUtils.waitForUrlContains(
                "/checkout-complete.html");

        waitUtils.waitForText(
                pageTitle,
                "Checkout: Complete!");

        waitUtils.waitForVisibility(
                confirmationHeader);
    }

    // Page validation

    public String getCompletePageTitle() {

        return getText(pageTitle);
    }

    public boolean isCompletePageDisplayed() {

        waitForCompletePageToLoad();

        return "Checkout: Complete!"
                .equals(getCompletePageTitle());
    }

    // Confirmation information

    public String getConfirmationHeader() {

        waitForCompletePageToLoad();

        return getText(confirmationHeader);
    }

    public String getConfirmationText() {

        return getText(confirmationText);
    }

    // Navigation

    public void clickBackHome() {

        logger.info(
                "Returning to Products page");

        click(backHomeButton);

        waitUtils.waitForUrlContains(
                "/inventory.html");
    }
}
