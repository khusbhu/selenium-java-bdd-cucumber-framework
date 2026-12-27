
package com.automation.stepdefinitions;

import com.automation.context.ScenarioContext;
import com.automation.pages.ProductsPage;

import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.cucumber.datatable.DataTable;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import org.testng.Assert;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ProductsSteps {

    private static final Logger logger =
            LogManager.getLogger(ProductsSteps.class);

    private final ScenarioContext context;

    public ProductsSteps(ScenarioContext context) {

        this.context = context;
    }

    private ProductsPage getProductsPage() {

        return context.getPageObjectManager()
                .getProductsPage();
    }

    @Then("the products page should be displayed")
    public void verifyProductsPage() {

        Assert.assertEquals(
                getProductsPage().getProductsTitle(),
                "Products",
                "Products page is not displayed");

        logger.info("Products page verified");
    }

    @Then("the products page URL should be correct")
    public void verifyProductsPageUrl() {

        Assert.assertTrue(
                getProductsPage().getProductsPageUrl()
                        .contains("/inventory.html"),
                "Products page URL is incorrect");
    }

    @Then("the first product name should be {string}")
    public void verifyFirstProductName(
            String expectedName) {

        Assert.assertEquals(
                getProductsPage().getFirstProductName(),
                expectedName,
                "First product name is incorrect");
    }

    @Then("{int} products should be displayed")
    public void verifyProductCount(int expectedCount) {

        int actualCount =
                getProductsPage().getProductCount();

        Assert.assertEquals(
                actualCount,
                expectedCount,
                "Product count does not match");
    }

    @Then("the following products should be displayed:")
    public void verifyProductNames(DataTable dataTable) {

        List<String> expectedNames =
                dataTable.asList(String.class);

        List<String> actualNames =
                getProductsPage().getAllProductNames();

        List<String> sortedExpected =
                new ArrayList<>(expectedNames);

        List<String> sortedActual =
                new ArrayList<>(actualNames);

        Collections.sort(sortedExpected);

        Collections.sort(sortedActual);

        Assert.assertEquals(
                sortedActual,
                sortedExpected,
                "Product names do not match");
    }

    @Then("the price of {string} should be {string}")
    public void verifyProductPrice(
            String productName,
            String expectedPrice) {

        BigDecimal actual =
                getProductsPage()
                        .getProductPrice(productName);

        BigDecimal expected =
                new BigDecimal(expectedPrice);

        Assert.assertEquals(
                actual.compareTo(expected),
                0,
                "Incorrect price for: " + productName);
    }

    @When("the user sorts products by {string}")
    public void sortProducts(String sortOption) {

        getProductsPage().sortProducts(sortOption);

        Assert.assertEquals(
                getProductsPage()
                        .getSelectedSortOption(),
                sortOption,
                "Incorrect sorting option selected");
    }

    @Then("product names should be sorted in {string} order")
    public void verifyNameSorting(String order) {

        List<String> actual =
                getProductsPage().getAllProductNames();

        List<String> expected =
                new ArrayList<>(actual);

        switch (order) {

            case "ascending":
                Collections.sort(expected);
                break;

            case "descending":
                expected.sort(
                        Collections.reverseOrder());
                break;

            default:
                throw new IllegalArgumentException(
                        "Invalid sorting order: " + order);
        }

        logger.debug("Actual names: {}", actual);

        logger.debug("Expected names: {}", expected);

        Assert.assertEquals(
                actual,
                expected,
                "Products are not sorted correctly");
    }

    @Then("product prices should be sorted in {string} order")
    public void verifyPriceSorting(String order) {

        List<BigDecimal> actual =
                getProductsPage().getAllProductPrices();

        List<BigDecimal> expected =
                new ArrayList<>(actual);

        switch (order) {

            case "ascending":
                Collections.sort(expected);
                break;

            case "descending":
                expected.sort(
                        Collections.reverseOrder());
                break;

            default:
                throw new IllegalArgumentException(
                        "Invalid sorting order: " + order);
        }

        logger.debug("Actual prices: {}", actual);

        logger.debug("Expected prices: {}", expected);

        Assert.assertEquals(
                actual,
                expected,
                "Product prices are not sorted correctly");
    }
}
