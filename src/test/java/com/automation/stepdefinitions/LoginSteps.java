
package com.automation.stepdefinitions;

import com.automation.context.ScenarioContext;
import com.automation.pages.LoginPage;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

import org.testng.Assert;

import java.util.Map;

public class LoginSteps {

    private final ScenarioContext context;

    public LoginSteps(ScenarioContext context) {

        this.context = context;
    }

    private LoginPage getLoginPage() {

        return context.getPageObjectManager()
                .getLoginPage();
    }

    @Given("the user is on the SauceDemo login page")
    public void openLoginPage() {

        getLoginPage().openLoginPage();
    }

    @When("the user enters username {string}")
    public void enterUsername(String username) {

        getLoginPage().enterUsername(username);
    }

    @When("the user enters password {string}")
    public void enterPassword(String password) {

        getLoginPage().enterPassword(password);
    }

    @When("the user clicks the login button")
    public void clickLoginButton() {

        getLoginPage().clickLoginButton();
    }

    @When("the user logs in with username {string} and password {string}")
    public void loginWithCredentials(
            String username, String password) {

        getLoginPage().login(username, password);
    }

    @When("the user logs in using the following credentials")
    public void loginUsingDataTable(DataTable dataTable) {

        Map<String, String> credentials =
                dataTable.asMap(
                        String.class, String.class);

        getLoginPage().login(
                credentials.get("username"),
                credentials.get("password"));
    }

    @Then("the login error {string} should be displayed")
    public void verifyLoginError(String expectedError) {

        Assert.assertEquals(
                getLoginPage().getLoginErrorMessage(),
                expectedError,
                "Login error message does not match");
    }
}
