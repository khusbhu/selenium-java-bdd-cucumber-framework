
package com.automation.pages;

import com.automation.utils.ConfigReader;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.math.BigDecimal;
import java.time.Duration;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class CartPage extends BasePage {

    private static final Logger logger =
            LogManager.getLogger(CartPage.class);

    private final WebDriverWait cartWait;

    // ==========================================
    // Locators
    // ==========================================

    private final By cartTitle =
            By.className("title");

    private final By cartItems =
            By.className("cart_item");

    private final By productName =
            By.className("inventory_item_name");

    private final By productPrice =
            By.className("inventory_item_price");

    private final By productQuantity =
            By.className("cart_quantity");

    private final By removeButton =
            By.cssSelector(
                    "button[data-test^='remove']");

    private final By continueShoppingButton =
            By.id("continue-shopping");

    private final By checkoutButton =
            By.id("checkout");

    // ==========================================
    // Constructor
    // ==========================================

    public CartPage(WebDriver driver) {

        super(driver);

        cartWait = new WebDriverWait(
                driver,
                Duration.ofSeconds(
                        ConfigReader.getIntProperty(
                                "explicit.wait")));
    }

    // ==========================================
    // Page Synchronization
    // ==========================================

    public void waitForCartPageToLoad() {

        logger.debug(
                "Waiting for shopping cart page");

        cartWait.until(
                ExpectedConditions.urlContains(
                        "/cart.html"));

        cartWait.until(
                ExpectedConditions
                        .textToBePresentInElementLocated(
                                cartTitle,
                                "Your Cart"));

        logger.debug(
                "Shopping cart page loaded");
    }

    public boolean waitForCartItemCount(
            int expectedCount) {

        waitForCartPageToLoad();

        logger.info(
                "Waiting for cart item count: {}",
                expectedCount);

        try {

            cartWait.until(
                    ExpectedConditions
                            .numberOfElementsToBe(
                                    cartItems,
                                    expectedCount));

            logger.debug(
                    "Expected cart item count reached: {}",
                    expectedCount);

            return true;

        } catch (TimeoutException e) {

            logger.error(
                    "Cart count wait timed out. "
                            + "Expected: {} | Actual: {}",
                    expectedCount,
                    driver.findElements(cartItems).size());

            return false;
        }
    }

    // ==========================================
    // Page Validation
    // ==========================================

    public String getCartTitle() {

        return getText(cartTitle);
    }

    public boolean isCartPageDisplayed() {

        waitForCartPageToLoad();

        return "Your Cart".equals(
                getCartTitle());
    }

    // ==========================================
    // Cart Information
    // ==========================================

    public int getCartItemCount() {

        waitForCartPageToLoad();

        int count =
                driver.findElements(cartItems)
                        .size();

        logger.info(
                "Actual cart item count: {}", count);

        return count;
    }

    public Map<String, BigDecimal> getCartProducts() {

        waitForCartPageToLoad();

        Map<String, BigDecimal> products =
                new LinkedHashMap<>();

        List<WebElement> items =
                driver.findElements(cartItems);

        for (WebElement item : items) {

            String name =
                    item.findElement(productName)
                            .getText();

            String price =
                    item.findElement(productPrice)
                            .getText()
                            .replace("$", "")
                            .trim();

            BigDecimal previousPrice =
                    products.put(
                            name,
                            new BigDecimal(price));

            if (previousPrice != null) {

                throw new IllegalStateException(
                        "Duplicate cart product: " + name);
            }
        }

        logger.debug(
                "Products displayed in cart: {}",
                products);

        return products;
    }

    // ==========================================
    // Dynamic Product Search
    // ==========================================

    private WebElement findCartProduct(
            String expectedName) {

        waitForCartPageToLoad();

        List<WebElement> items =
                driver.findElements(cartItems);

        for (WebElement item : items) {

            String actualName =
                    item.findElement(productName)
                            .getText();

            if (actualName.equals(expectedName)) {

                return item;
            }
        }

        throw new NoSuchElementException(
                "Cart product not found: "
                        + expectedName);
    }

    // ==========================================
    // Product Quantity
    // ==========================================

    public int getProductQuantity(String name) {

        WebElement item =
                findCartProduct(name);

        String quantity =
                item.findElement(productQuantity)
                        .getText();

        return Integer.parseInt(quantity);
    }

    // ==========================================
    // Remove Product
    // ==========================================

    public void removeProduct(String name) {

        logger.info(
                "Removing product from cart: {}", name);

        WebElement item =
                findCartProduct(name);

        item.findElement(removeButton).click();

        cartWait.until(currentDriver ->

                currentDriver.findElements(cartItems)
                        .stream()
                        .noneMatch(cartItem ->
                                cartItem.findElement(productName)
                                        .getText()
                                        .equals(name)));

        logger.info(
                "Product removed from cart: {}", name);
    }

    // ==========================================
    // Empty Cart Validation
    // ==========================================

    public boolean isCartEmpty() {

        return waitForCartItemCount(0);
    }

    // ==========================================
    // Navigation Methods
    // ==========================================

    public void continueShopping() {

        logger.info("Continuing shopping");

        click(continueShoppingButton);

        cartWait.until(
                ExpectedConditions.urlContains(
                        "/inventory.html"));
    }

    public boolean isCheckoutButtonEnabled() {

        return waitUtils
                .waitForVisibility(checkoutButton)
                .isEnabled();
    }

    public void clickCheckout() {

        logger.info("Proceeding to checkout");

        click(checkoutButton);
    }
}
