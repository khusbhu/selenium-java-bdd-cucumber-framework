
package com.automation.pages;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.support.ui.Select;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class ProductsPage extends BasePage {

    private static final Logger logger =
            LogManager.getLogger(ProductsPage.class);

    // ==========================================
    // Locators
    // ==========================================

    private final By productsTitle =
            By.className("title");

    private final By productItems =
            By.className("inventory_item");

    private final By productNames =
            By.className("inventory_item_name");

    private final By productPrices =
            By.className("inventory_item_price");

    private final By productDescriptions =
            By.className("inventory_item_desc");

    private final By sortDropdown =
            By.className("product_sort_container");

    private final By addToCartButton =
            By.cssSelector(
                    "button[data-test^='add-to-cart']");

    private final By removeButton =
            By.cssSelector(
                    "button[data-test^='remove']");

    private final By shoppingCartLink =
            By.className("shopping_cart_link");

    private final By shoppingCartBadge =
            By.className("shopping_cart_badge");

    // ==========================================
    // Constructor
    // ==========================================

    public ProductsPage(WebDriver driver) {

        super(driver);
    }

    // ==========================================
    // Page Validation Methods
    // ==========================================

    public String getProductsTitle() {

        return getText(productsTitle);
    }

    public boolean isProductsPageDisplayed() {

        return "Products".equals(
                getProductsTitle());
    }

    public String getProductsPageUrl() {

        return getCurrentUrl();
    }

    // ==========================================
    // Product Information Methods
    // ==========================================

    public String getFirstProductName() {

        return getText(productNames);
    }

    public int getProductCount() {

        int count =
                getElements(productItems).size();

        logger.info(
                "Total products displayed: {}", count);

        return count;
    }

    public List<String> getAllProductNames() {

        List<WebElement> elements =
                getElements(productNames);

        List<String> names = new ArrayList<>();

        for (WebElement element : elements) {

            names.add(element.getText());
        }

        logger.debug(
                "Product names retrieved: {}", names);

        return names;
    }

    public List<BigDecimal> getAllProductPrices() {

        List<WebElement> elements =
                getElements(productPrices);

        List<BigDecimal> prices =
                new ArrayList<>();

        for (WebElement element : elements) {

            String price = element.getText()
                    .replace("$", "")
                    .trim();

            prices.add(new BigDecimal(price));
        }

        logger.debug(
                "Product prices retrieved: {}", prices);

        return prices;
    }

    public List<String> getAllProductDescriptions() {

        List<WebElement> elements =
                getElements(productDescriptions);

        List<String> descriptions =
                new ArrayList<>();

        for (WebElement element : elements) {

            descriptions.add(element.getText());
        }

        logger.debug(
                "Retrieved {} product descriptions",
                descriptions.size());

        return descriptions;
    }

    // ==========================================
    // Dynamic Product Search
    // ==========================================

    private WebElement findProduct(String productName) {

        logger.debug(
                "Searching for product: {}", productName);

        List<WebElement> items =
                getElements(productItems);

        for (WebElement item : items) {

            String actualName =
                    item.findElement(productNames)
                            .getText();

            if (actualName.equals(productName)) {

                logger.debug(
                        "Product found: {}", productName);

                return item;
            }
        }

        logger.error(
                "Product not found: {}", productName);

        throw new NoSuchElementException(
                "Product not found: " + productName);
    }

    public BigDecimal getProductPrice(
            String productName) {

        WebElement product =
                findProduct(productName);

        String price = product
                .findElement(productPrices)
                .getText()
                .replace("$", "")
                .trim();

        BigDecimal amount =
                new BigDecimal(price);

        logger.debug(
                "Product: {} | Price: {}",
                productName, amount);

        return amount;
    }

    // ==========================================
    // Product Sorting Methods
    // ==========================================

    public void sortProducts(String sortOption) {

        logger.info(
                "Sorting products using: {}", sortOption);

        WebElement dropdown =
                waitUtils.waitForClickable(sortDropdown);

        Select select = new Select(dropdown);

        select.selectByVisibleText(sortOption);
    }

    public String getSelectedSortOption() {

        WebElement dropdown =
                waitUtils.waitForVisibility(sortDropdown);

        Select select = new Select(dropdown);

        return select.getFirstSelectedOption()
                .getText();
    }

    public List<String> getAllSortOptions() {

        WebElement dropdown =
                waitUtils.waitForVisibility(sortDropdown);

        Select select = new Select(dropdown);

        List<String> options = new ArrayList<>();

        for (WebElement option : select.getOptions()) {

            options.add(option.getText());
        }

        logger.debug(
                "Available sorting options: {}", options);

        return options;
    }

    // ==========================================
    // Shopping Cart Methods - Day 9
    // ==========================================

    public void addProductToCart(
            String productName) {

        logger.info(
                "Adding product to cart: {}",
                productName);

        WebElement product =
                findProduct(productName);

        WebElement button =
                product.findElement(addToCartButton);

        button.click();

        logger.debug(
                "Add to cart button clicked for: {}",
                productName);
    }

    public void removeProductFromInventory(
            String productName) {

        logger.info(
                "Removing product from inventory: {}",
                productName);

        WebElement product =
                findProduct(productName);

        WebElement button =
                product.findElement(removeButton);

        button.click();

        logger.debug(
                "Remove button clicked for: {}",
                productName);
    }

    public int getCartCount() {

        List<WebElement> badges =
                driver.findElements(shoppingCartBadge);

        if (badges.isEmpty()) {

            logger.debug("Shopping cart is empty");

            return 0;
        }

        int count = Integer.parseInt(
                badges.get(0).getText());

        logger.debug(
                "Shopping cart badge count: {}", count);

        return count;
    }

    public void openShoppingCart() {

        logger.info("Opening shopping cart");

        click(shoppingCartLink);
    }

    // ==========================================
    // Product Button Validation Methods
    // ==========================================

    public boolean isRemoveButtonDisplayed(
            String productName) {

        WebElement product =
                findProduct(productName);

        List<WebElement> buttons =
                product.findElements(removeButton);

        return !buttons.isEmpty()
                && buttons.get(0).isDisplayed();
    }

    public boolean isAddToCartButtonDisplayed(
            String productName) {

        WebElement product =
                findProduct(productName);

        List<WebElement> buttons =
                product.findElements(addToCartButton);

        return !buttons.isEmpty()
                && buttons.get(0).isDisplayed();
    }

    public boolean areAddToCartButtonsAvailable() {

        List<WebElement> items =
                getElements(productItems);

        if (items.isEmpty()) {

            return false;
        }

        for (WebElement item : items) {

            List<WebElement> buttons =
                    item.findElements(addToCartButton);

            if (buttons.size() != 1) {

                return false;
            }

            WebElement button = buttons.get(0);

            if (!button.isDisplayed()
                    || !button.isEnabled()) {

                return false;
            }
        }

        return true;
    }
}
