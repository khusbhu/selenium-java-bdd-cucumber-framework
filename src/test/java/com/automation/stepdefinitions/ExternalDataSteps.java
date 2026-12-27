
package com.automation.stepdefinitions;

import com.automation.context.ScenarioContext;

import com.automation.managers.TestDataManager;

import com.automation.models.Customer;

import com.automation.pages.CheckoutPage;

import io.cucumber.java.en.When;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ExternalDataSteps {

    private static final Logger logger =
            LogManager.getLogger(
                    ExternalDataSteps.class);

    private final ScenarioContext context;

    public ExternalDataSteps(
            ScenarioContext context) {

        this.context = context;
    }

    private CheckoutPage getCheckoutPage() {

        return context.getPageObjectManager()
                .getCheckoutPage();
    }

    @When("the user enters customer information for {string} from {string}")
    public void enterCustomerFromExternalData(
            String dataKey,
            String source) {

        logger.info(
                "Loading checkout data | Key: {} | Source: {}",
                dataKey, source);

        Customer customer =
                TestDataManager.getCustomer(
                        source,
                        dataKey);

        getCheckoutPage()
                .enterCustomerInformation(customer);
    }
}
