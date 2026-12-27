package com.automation.stepdefinitions;

import com.automation.context.ScenarioContext;
import com.automation.pages.AdvancedInteractionsPage;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

import org.testng.Assert;

public class AdvancedInteractionsSteps {

    private final ScenarioContext context;

    public AdvancedInteractionsSteps(
            ScenarioContext context) {

        this.context = context;
    }

    private AdvancedInteractionsPage getPage() {

        return context.getPageObjectManager()
                .getAdvancedInteractionsPage();
    }

    @Given("the user opens the practice page {string}")
    public void openPracticePage(String pagePath) {

        getPage().openPracticePage(pagePath);
    }

    // Mouse hover

    @When("the user hovers over the first user image")
    public void hoverOverFirstUser() {

        getPage().hoverOverFirstUser();
    }

    @Then("the user caption should contain {string}")
    public void verifyUserCaption(String expected) {

        Assert.assertTrue(
                getPage().getFirstUserCaption()
                        .contains(expected),
                "User caption is incorrect");
    }

    // Alerts

    @When("the user opens a simple JavaScript alert")
    public void openSimpleAlert() {

        getPage().openSimpleAlert();
    }

    @When("the user opens a confirmation alert")
    public void openConfirmationAlert() {

        getPage().openConfirmationAlert();
    }

    @When("the user opens a prompt alert")
    public void openPromptAlert() {

        getPage().openPromptAlert();
    }

    @Then("the JavaScript alert text should be {string}")
    public void verifyAlertText(String expected) {

        Assert.assertEquals(
                getPage().getAlertText(),
                expected,
                "Alert text is incorrect");
    }

    @When("the user accepts the JavaScript alert")
    public void acceptAlert() {

        getPage().acceptAlert();
    }

    @When("the user dismisses the JavaScript alert")
    public void dismissAlert() {

        getPage().dismissAlert();
    }

    @When("the user enters {string} into the prompt and accepts it")
    public void enterPromptText(String text) {

        getPage().enterPromptText(text);
    }

    @Then("the alert result should be {string}")
    public void verifyAlertResult(String expected) {

        Assert.assertEquals(
                getPage().getAlertResult(),
                expected,
                "Alert result is incorrect");
    }

    // Right-click

    @When("the user right-clicks the context menu")
    public void rightClickContextMenu() {

        getPage().rightClickContextMenu();
    }

    // Frames

    @Then("the text inside frame {string} should be {string}")
    public void verifyFrameText(
            String frameName,
            String expectedText) {

        Assert.assertEquals(
                getPage().getNestedFrameText(frameName),
                expectedText,
                "Frame text is incorrect");
    }

    // Windows

    @When("the user opens and switches to a new window")
    public void switchToNewWindow() {

        getPage().openAndSwitchToNewWindow();
    }

    @Then("the practice page heading should be {string}")
    public void verifyPageHeading(String expected) {

        Assert.assertEquals(
                getPage().getPageHeading(),
                expected,
                "Page heading is incorrect");
    }

    @Then("there should be {int} browser windows")
    public void verifyWindowCount(int expected) {

        Assert.assertEquals(
                getPage().getWindowCount(),
                expected,
                "Window count is incorrect");
    }

    @When("the user closes the child window")
    public void closeChildWindow() {

        getPage().closeChildWindow();
    }

    // File upload

    @When("the user uploads the sample test file")
    public void uploadFile() {

        getPage().uploadSampleFile();
    }

    @Then("the uploaded file name should be {string}")
    public void verifyUploadedFile(String expected) {

        Assert.assertEquals(
                getPage().getUploadedFileName(),
                expected,
                "Uploaded file name is incorrect");
    }

    // Web tables

    @Then("the web table should contain {int} rows")
    public void verifyTableRows(int expected) {

        Assert.assertEquals(
                getPage().getTableRowCount(),
                expected,
                "Table row count is incorrect");
    }

    @Then("the web table should contain {int} columns")
    public void verifyTableColumns(int expected) {

        Assert.assertEquals(
                getPage().getTableColumnCount(),
                expected,
                "Table column count is incorrect");
    }

    @Then("for table column {string} with value {string} the {string} should be {string}")
    public void verifyTableCell(
            String searchColumn,
            String searchValue,
            String targetColumn,
            String expectedValue) {

        String actualValue =
                getPage().getCustomerTableValue(
                        searchColumn,
                        searchValue,
                        targetColumn);

        Assert.assertEquals(
                actualValue,
                expectedValue,
                "Table cell value is incorrect");
    }

    // Dynamic loading

    @When("the user starts dynamic loading")
    public void startDynamicLoading() {

        getPage().startDynamicLoading();
    }

    @Then("the dynamically loaded text should be {string}")
    public void verifyDynamicText(String expected) {

        Assert.assertEquals(
                getPage().getDynamicLoadingResult(),
                expected,
                "Dynamic text is incorrect");
    }

    // Keyboard interactions

    @When("the user presses the Enter key")
    public void pressEnterKey() {

        getPage().pressEnterKey();
    }

    @Then("the keyboard result should be {string}")
    public void verifyKeyboardResult(String expected) {

        Assert.assertEquals(
                getPage().getKeyResult(),
                expected,
                "Keyboard result is incorrect");
    }

    // Drag and drop

    @When("the user drags column A onto column B")
    public void dragAndDrop() {

        getPage().dragColumnAToColumnB();
    }

    @Then("the first column heading should be {string}")
    public void verifyFirstColumnHeading(
            String expected) {

        Assert.assertEquals(
                getPage().getFirstColumnHeading(),
                expected,
                "Drag and drop did not update the column");
    }

    // Shadow DOM

    @Then("the shadow paragraph should contain {string}")
    public void verifyShadowParagraph(String expected) {

        Assert.assertTrue(
                getPage().getShadowParagraphText()
                        .contains(expected),
                "Shadow DOM text is incorrect");
    }
}
