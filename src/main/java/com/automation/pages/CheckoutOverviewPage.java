
package com.automation.pages;

import com.automation.utils.ConfigReader;
import com.automation.utils.PriceUtils;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.math.BigDecimal;
import java.time.Duration;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class CheckoutOverviewPage extends BasePage {

    private static final Logger logger =
            LogManager.getLogger(
                    CheckoutOverviewPage.class);

    private final WebDriverWait overviewWait;

    // Locators

    private final By pageTitle =
            By.className("title");

    private final By productItems =
            By.className("cart_item");

    private final By productName =
            By.className("inventory_item_name");

    private final By productPrice =
            By.className("inventory_item_price");

    private final By productQuantity =
            By.className("cart_quantity");

    private final By subtotalLabel =
            By.className("summary_subtotal_label");

    private final By taxLabel =
            By.className("summary_tax_label");

    private final By totalLabel =
            By.className("summary_total_label");

    private final By paymentInformation =
            By.cssSelector(
                    "[data-test='payment-info-value']");

    private final By shippingInformation =
            By.cssSelector(
                    "[data-test='shipping-info-value']");

    private final By finishButton =
            By.id("finish");

    private final By cancelButton =
            By.id("cancel");

    // Constructor

    public CheckoutOverviewPage(WebDriver driver) {

        super(driver);

        overviewWait = new WebDriverWait(
                driver,
                Duration.ofSeconds(
                        ConfigReader.getIntProperty(
                                "explicit.wait")));
    }

    // Page synchronization

    public void waitForOverviewPageToLoad() {

        waitUtils.waitForUrlContains(
                "/checkout-step-two.html");

        waitUtils.waitForText(
                pageTitle,
                "Checkout: Overview");

        waitUtils.waitForVisibility(
                totalLabel);
    }

    public void waitForProductCount(
            int expectedCount) {

        waitForOverviewPageToLoad();

        overviewWait.until(
                ExpectedConditions.numberOfElementsToBe(
                        productItems,
                        expectedCount));
    }

    // Page validation

    public String getOverviewTitle() {

        return getText(pageTitle);
    }

    public boolean isOverviewPageDisplayed() {

        waitForOverviewPageToLoad();

        return "Checkout: Overview"
                .equals(getOverviewTitle());
    }

    // Product information

    public int getProductCount() {

        waitForOverviewPageToLoad();

        return driver.findElements(productItems)
                .size();
    }

    public Map<String, BigDecimal> getOrderProducts() {

        waitForOverviewPageToLoad();

        Map<String, BigDecimal> products =
                new LinkedHashMap<>();

        List<WebElement> items =
                driver.findElements(productItems);

        for (WebElement item : items) {

            String name =
                    item.findElement(productName)
                            .getText();

            BigDecimal price =
                    PriceUtils.parsePrice(
                            item.findElement(productPrice)
                                    .getText());

            BigDecimal previousPrice =
                    products.put(name, price);

            if (previousPrice != null) {

                throw new IllegalStateException(
                        "Duplicate order product: "
                                + name);
            }
        }

        logger.debug(
                "Order overview products: {}",
                products);

        return products;
    }

    public Map<String, Integer> getOrderQuantities() {

        waitForOverviewPageToLoad();

        Map<String, Integer> quantities =
                new LinkedHashMap<>();

        List<WebElement> items =
                driver.findElements(productItems);

        for (WebElement item : items) {

            String name =
                    item.findElement(productName)
                            .getText();

            int quantity = Integer.parseInt(
                    item.findElement(productQuantity)
                            .getText());

            quantities.put(name, quantity);
        }

        return quantities;
    }

    // Order summary

    public BigDecimal getSubtotal() {

        return PriceUtils.parseSummaryAmount(
                getText(subtotalLabel));
    }

    public BigDecimal getTax() {

        return PriceUtils.parseSummaryAmount(
                getText(taxLabel));
    }

    public BigDecimal getTotal() {

        return PriceUtils.parseSummaryAmount(
                getText(totalLabel));
    }

    public String getPaymentInformation() {

        return getText(paymentInformation);
    }

    public String getShippingInformation() {

        return getText(shippingInformation);
    }

    // Navigation

    public void clickFinish() {

        logger.info("Submitting checkout order");

        click(finishButton);
    }

    public void clickCancel() {

        logger.info(
                "Cancelling checkout overview");

        click(cancelButton);

        waitUtils.waitForUrlContains(
                "/inventory.html");
    }
}
