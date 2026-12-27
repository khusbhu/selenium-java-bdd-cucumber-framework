package com.automation.stepdefinitions;

import com.automation.context.ScenarioContext;
import io.cucumber.java.en.Then;
import org.testng.Assert;

public class ValidationSteps {

    private final ScenarioContext context;

    public ValidationSteps(ScenarioContext context) {

        this.context = context;
    }

    @Then("the remembered product name should be {string}")
    public void verifyRememberedProduct(
            String expectedProduct) {

        Assert.assertTrue(
                context.containsTestData("selectedProduct"),
                "Selected product was not stored in ScenarioContext");

        String actualProduct =
                (String) context.getTestData(
                        "selectedProduct");

        Assert.assertEquals(
                actualProduct,
                expectedProduct,
                "Remembered product does not match");
    }
}
