
package com.automation.stepdefinitions;

import com.automation.context.ScenarioContext;
import com.automation.pages.ProductsPage;
import com.automation.pages.CartPage;

import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.cucumber.datatable.DataTable;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import org.testng.Assert;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

public class CartSteps {

    private static final Logger logger =
            LogManager.getLogger(CartSteps.class);

    private final ScenarioContext context;

    public CartSteps(ScenarioContext context) {

        this.context = context;
    }

    private ProductsPage getProductsPage() {

        return context.getPageObjectManager()
                .getProductsPage();
    }

    private CartPage getCartPage() {

        return context.getPageObjectManager()
                .getCartPage();
    }

    // ==========================================
    // Add Products
    // ==========================================

    @When("the user adds {string} to the cart")
    public void addProduct(String productName) {

        BigDecimal price =
                getProductsPage()
                        .getProductPrice(productName);

        getProductsPage()
                .addProductToCart(productName);

        context.addSelectedProduct(
                productName, price);

        logger.info(
                "Selected product: {} | Price: {}",
                productName, price);
    }

    @When("the user adds the following products to the cart:")
    public void addMultipleProducts(
            DataTable dataTable) {

        List<String> products =
                dataTable.asList(String.class);

        for (String product : products) {

            addProduct(product);
        }
    }

    // ==========================================
    // Cart Badge Validation
    // ==========================================

    @Then("the cart badge count should be {int}")
    public void verifyCartBadge(int expectedCount) {

        int actualCount =
                getProductsPage().getCartCount();

        Assert.assertEquals(
                actualCount,
                expectedCount,
                "Cart badge count is incorrect");

        logger.info(
                "Cart badge count verified: {}",
                actualCount);
    }

    // ==========================================
    // Cart Navigation
    // ==========================================

    @When("the user opens the shopping cart")
    public void openCart() {

        getProductsPage().openShoppingCart();

        getCartPage().waitForCartPageToLoad();
    }

    @Then("the shopping cart page should be displayed")
    public void verifyCartPage() {

        Assert.assertTrue(
                getCartPage().isCartPageDisplayed(),
                "Shopping cart page is not displayed");
    }

    // ==========================================
    // Cart Count Validation
    // ==========================================

    @Then("the cart should contain {int} products")
    public void verifyCartCount(int expectedCount) {

        boolean countReached =
                getCartPage()
                        .waitForCartItemCount(expectedCount);

        int actualCount =
                getCartPage().getCartItemCount();

        logger.info(
                "Expected cart count: {} | Actual: {}",
                expectedCount, actualCount);

        Assert.assertEquals(
                actualCount,
                expectedCount,
                "Cart product count is incorrect");

        Assert.assertTrue(
                countReached,
                "Expected cart count was not reached "
                        + "within the configured timeout");
    }

    // ==========================================
    // Product Name and Price Validation
    // ==========================================

    @Then("the cart products should match the selected products")
    public void verifyCartProducts() {

        Map<String, BigDecimal> expected =
                context.getSelectedProducts();

        Assert.assertTrue(
                getCartPage()
                        .waitForCartItemCount(expected.size()),
                "Expected cart item count was not reached");

        Map<String, BigDecimal> actual =
                getCartPage().getCartProducts();

        logger.info(
                "Expected cart products: {}", expected);

        logger.info(
                "Actual cart products: {}", actual);

        Assert.assertEquals(
                actual.keySet(),
                expected.keySet(),
                "Cart product names do not match");

        Assert.assertEquals(
                getCartPage().getCartItemCount(),
                expected.size(),
                "Cart product count does not match");

        for (Map.Entry<String, BigDecimal> entry
                : expected.entrySet()) {

            String productName =
                    entry.getKey();

            BigDecimal expectedPrice =
                    entry.getValue();

            BigDecimal actualPrice =
                    actual.get(productName);

            Assert.assertEquals(
                    actualPrice.compareTo(expectedPrice),
                    0,
                    "Incorrect price for: " + productName);
        }

        logger.info(
                "Cart product names and prices verified");
    }

    // ==========================================
    // Remove Products
    // ==========================================

    @When("the user removes {string} from the cart")
    public void removeProduct(String productName) {

        getCartPage().removeProduct(productName);

        context.removeSelectedProduct(productName);
    }

    @When("the user removes all products from the cart")
    public void removeAllProducts() {

        Map<String, BigDecimal> products =
                getCartPage().getCartProducts();

        for (String product : products.keySet()) {

            getCartPage().removeProduct(product);
        }

        context.clearSelectedProducts();
    }

    @Then("the shopping cart should be empty")
    public void verifyEmptyCart() {

        Assert.assertTrue(
                getCartPage().isCartEmpty(),
                "Shopping cart is not empty");
    }

    // ==========================================
    // Continue Shopping
    // ==========================================

    @When("the user continues shopping")
    public void continueShopping() {

        getCartPage().continueShopping();
    }

    // ==========================================
    // Product Quantity
    // ==========================================

    @Then("the quantity of {string} should be {int}")
    public void verifyProductQuantity(
            String productName,
            int expectedQuantity) {

        Assert.assertEquals(
                getCartPage()
                        .getProductQuantity(productName),
                expectedQuantity,
                "Incorrect product quantity");
    }

    // ==========================================
    // Checkout Button
    // ==========================================

    @Then("the checkout button should be enabled")
    public void verifyCheckoutButton() {

        Assert.assertTrue(
                getCartPage().isCheckoutButtonEnabled(),
                "Checkout button is disabled");
    }

    // ==========================================
    // Remove Product from Inventory
    // ==========================================

    @When("the user removes {string} from the products page")
    public void removeProductFromInventory(
            String productName) {

        getProductsPage()
                .removeProductFromInventory(productName);

        context.removeSelectedProduct(productName);
    }
}
