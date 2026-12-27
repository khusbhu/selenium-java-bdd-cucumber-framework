
package com.automation.pages;

import com.automation.models.Customer;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutPage extends BasePage {

    private static final Logger logger =
            LogManager.getLogger(CheckoutPage.class);

    // Locators

    private final By pageTitle =
            By.className("title");

    private final By firstNameInput =
            By.id("first-name");

    private final By lastNameInput =
            By.id("last-name");

    private final By postalCodeInput =
            By.id("postal-code");

    private final By continueButton =
            By.id("continue");

    private final By cancelButton =
            By.id("cancel");

    private final By errorMessage =
            By.cssSelector("[data-test='error']");

    // Constructor

    public CheckoutPage(WebDriver driver) {

        super(driver);
    }

    // Page synchronization

    public void waitForCheckoutPageToLoad() {

        waitUtils.waitForUrlContains(
                "/checkout-step-one.html");

        waitUtils.waitForText(
                pageTitle,
                "Checkout: Your Information");

        waitUtils.waitForVisibility(
                firstNameInput);
    }

    // Page validation

    public String getCheckoutTitle() {

        return getText(pageTitle);
    }

    public boolean isCheckoutPageDisplayed() {

        waitForCheckoutPageToLoad();

        return "Checkout: Your Information"
                .equals(getCheckoutTitle());
    }

    // Customer information

    public void enterFirstName(String firstName) {

        type(firstNameInput, firstName);
    }

    public void enterLastName(String lastName) {

        type(lastNameInput, lastName);
    }

    public void enterPostalCode(String postalCode) {

        type(postalCodeInput, postalCode);
    }

    public void enterCustomerInformation(
            Customer customer) {

        waitForCheckoutPageToLoad();

        logger.info(
                "Entering checkout customer information");

        enterFirstName(
                customer.getFirstName());

        enterLastName(
                customer.getLastName());

        enterPostalCode(
                customer.getPostalCode());
    }

    // Navigation

    public void clickContinue() {

        logger.info(
                "Clicking checkout Continue button");

        click(continueButton);
    }

    public void clickCancel() {

        logger.info(
                "Cancelling checkout information");

        click(cancelButton);

        waitUtils.waitForUrlContains(
                "/cart.html");
    }

    // Error validation

    public String getCheckoutErrorMessage() {

        String error = getText(errorMessage);

        logger.debug(
                "Checkout validation message: {}", error);

        return error;
    }
}
