package com.automation.stepdefinitions;

import com.automation.context.ScenarioContext;
import com.automation.models.Customer;

import com.automation.pages.CartPage;
import com.automation.pages.CheckoutPage;
import com.automation.pages.CheckoutOverviewPage;
import com.automation.pages.CheckoutCompletePage;

import com.automation.utils.ConfigReader;
import com.automation.utils.PriceUtils;

import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import org.testng.Assert;

import java.math.BigDecimal;
import java.util.Map;

public class CheckoutSteps {

    private static final Logger logger =
            LogManager.getLogger(CheckoutSteps.class);

    private final ScenarioContext context;

    public CheckoutSteps(ScenarioContext context) {

        this.context = context;
    }

    // Page object getters

    private CartPage getCartPage() {

        return context.getPageObjectManager()
                .getCartPage();
    }

    private CheckoutPage getCheckoutPage() {

        return context.getPageObjectManager()
                .getCheckoutPage();
    }

    private CheckoutOverviewPage getOverviewPage() {

        return context.getPageObjectManager()
                .getCheckoutOverviewPage();
    }

    private CheckoutCompletePage getCompletePage() {

        return context.getPageObjectManager()
                .getCheckoutCompletePage();
    }

    // Checkout navigation

    @When("the user proceeds to checkout")
    public void proceedToCheckout() {

        getCartPage().clickCheckout();

        getCheckoutPage()
                .waitForCheckoutPageToLoad();
    }

    @Then("the checkout information page should be displayed")
    public void verifyCheckoutInformationPage() {

        Assert.assertTrue(
                getCheckoutPage()
                        .isCheckoutPageDisplayed(),
                "Checkout information page is not displayed");
    }

    // Customer information

    @When("the user enters first name {string}, last name {string} and postal code {string}")
    public void enterCustomerInformation(
            String firstName,
            String lastName,
            String postalCode) {

        Customer customer = new Customer(
                firstName,
                lastName,
                postalCode);

        getCheckoutPage()
                .enterCustomerInformation(customer);
    }

    @When("the user continues to checkout overview")
    public void continueToOverview() {

        getCheckoutPage().clickContinue();
    }

    // Mandatory field validation

    @Then("the checkout error message should be {string}")
    public void verifyCheckoutError(
            String expectedError) {

        String actualError =
                getCheckoutPage()
                        .getCheckoutErrorMessage();

        Assert.assertEquals(
                actualError,
                expectedError,
                "Checkout error message is incorrect");

        logger.info(
                "Checkout validation message verified: {}",
                actualError);
    }

    // Overview validation

    @Then("the checkout overview page should be displayed")
    public void verifyOverviewPage() {

        Assert.assertTrue(
                getOverviewPage()
                        .isOverviewPageDisplayed(),
                "Checkout overview page is not displayed");
    }

    // Product validation

    @Then("the order products should match the selected products")
    public void verifyOrderProducts() {

        Map<String, BigDecimal> expected =
                context.getSelectedProducts();

        Assert.assertFalse(
                expected.isEmpty(),
                "No expected products stored in context");

        getOverviewPage()
                .waitForProductCount(expected.size());

        Map<String, BigDecimal> actual =
                getOverviewPage().getOrderProducts();

        logger.info(
                "Expected order products: {}", expected);

        logger.info(
                "Actual order products: {}", actual);

        Assert.assertEquals(
                actual.keySet(),
                expected.keySet(),
                "Order product names do not match");

        Assert.assertEquals(
                getOverviewPage().getProductCount(),
                expected.size(),
                "Order product count is incorrect");

        for (Map.Entry<String, BigDecimal> entry
                : expected.entrySet()) {

            String productName = entry.getKey();

            BigDecimal expectedPrice =
                    entry.getValue();

            BigDecimal actualPrice =
                    actual.get(productName);

            assertAmountEquals(
                    actualPrice,
                    expectedPrice,
                    "Incorrect price for " + productName);
        }
    }

    // Quantity validation

    @Then("all order product quantities should be {int}")
    public void verifyOrderQuantities(
            int expectedQuantity) {

        int expectedCount =
                context.getSelectedProducts().size();

        Assert.assertTrue(
                expectedCount > 0,
                "No expected order products");

        getOverviewPage()
                .waitForProductCount(expectedCount);

        Map<String, Integer> quantities =
                getOverviewPage().getOrderQuantities();

        Assert.assertEquals(
                quantities.keySet(),
                context.getSelectedProducts().keySet(),
                "Order quantity product names do not match");

        for (Map.Entry<String, Integer> entry
                : quantities.entrySet()) {

            Assert.assertEquals(
                    entry.getValue().intValue(),
                    expectedQuantity,
                    "Incorrect quantity for "
                            + entry.getKey());
        }
    }

    // Expected calculations

    private BigDecimal getExpectedSubtotal() {

        return PriceUtils.calculateSubtotal(
                context.getSelectedProducts().values());
    }

    private BigDecimal getExpectedTax() {

        BigDecimal taxRate = new BigDecimal(
                ConfigReader.getProperty("tax.rate"));

        return PriceUtils.calculateTax(
                getExpectedSubtotal(),
                taxRate);
    }

    private BigDecimal getExpectedTotal() {

        return PriceUtils.calculateTotal(
                getExpectedSubtotal(),
                getExpectedTax());
    }

    // Reusable monetary assertion

    private void assertAmountEquals(
            BigDecimal actual,
            BigDecimal expected,
            String message) {

        Assert.assertNotNull(
                actual,
                message + " - Actual amount is null");

        logger.info(
                "{} | Expected: {} | Actual: {}",
                message, expected, actual);

        Assert.assertTrue(
                actual.compareTo(expected) == 0,
                message
                        + " | Expected: " + expected
                        + " | Actual: " + actual);
    }

    // Subtotal validation

    @Then("the order subtotal should be correct")
    public void verifySubtotal() {

        BigDecimal expected =
                getExpectedSubtotal();

        BigDecimal actual =
                getOverviewPage().getSubtotal();

        assertAmountEquals(
                actual,
                expected,
                "Order subtotal");
    }

    // Tax validation

    @Then("the order tax should be correct")
    public void verifyTax() {

        BigDecimal expected =
                getExpectedTax();

        BigDecimal actual =
                getOverviewPage().getTax();

        assertAmountEquals(
                actual,
                expected,
                "Order tax");
    }

    // Total validation

    @Then("the order total should be correct")
    public void verifyTotal() {

        BigDecimal expected =
                getExpectedTotal();

        BigDecimal actual =
                getOverviewPage().getTotal();

        assertAmountEquals(
                actual,
                expected,
                "Order total");
    }

    // Payment and shipping information

    @Then("payment and shipping information should be displayed")
    public void verifyPaymentAndShipping() {

        Assert.assertFalse(
                getOverviewPage()
                        .getPaymentInformation().isBlank(),
                "Payment information is missing");

        Assert.assertFalse(
                getOverviewPage()
                        .getShippingInformation().isBlank(),
                "Shipping information is missing");
    }

    // Cancel checkout

    @When("the user cancels checkout information")
    public void cancelCheckoutInformation() {

        getCheckoutPage().clickCancel();

        getCartPage().waitForCartPageToLoad();
    }

    @When("the user cancels checkout overview")
    public void cancelCheckoutOverview() {

        getOverviewPage().clickCancel();
    }

    // Complete order

    @When("the user finishes the order")
    public void finishOrder() {

        getOverviewPage().clickFinish();

        getCompletePage()
                .waitForCompletePageToLoad();
    }

    @Then("the checkout complete page should be displayed")
    public void verifyCompletePage() {

        Assert.assertTrue(
                getCompletePage()
                        .isCompletePageDisplayed(),
                "Checkout complete page is not displayed");
    }

    @Then("the order confirmation message should be {string}")
    public void verifyOrderConfirmation(
            String expectedMessage) {

        String actualMessage =
                getCompletePage()
                        .getConfirmationHeader();

        Assert.assertEquals(
                actualMessage,
                expectedMessage,
                "Order confirmation message is incorrect");

        logger.info(
                "Order completed successfully");
    }

    // Return to Products page

    @When("the user returns to the products page")
    public void returnToProductsPage() {

        getCompletePage().clickBackHome();
    }
}
