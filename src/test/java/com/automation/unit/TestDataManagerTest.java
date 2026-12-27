package com.automation.unit;

import com.automation.managers.TestDataManager;
import com.automation.models.Customer;

import org.testng.Assert;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class TestDataManagerTest {

    @DataProvider(name = "dataSources")
    public Object[][] dataSources() {

        return new Object[][] {

                {"JSON"},
                {"Excel"},
                {"CSV"}
        };
    }

    @Test(dataProvider = "dataSources")
    public void verifyValidCustomer(
            String source) {

        Customer customer =
                TestDataManager.getCustomer(
                        source,
                        "validCustomer");

        Assert.assertEquals(
                customer.getFirstName(),
                "Test");

        Assert.assertEquals(
                customer.getLastName(),
                "Customer");

        Assert.assertEquals(
                customer.getPostalCode(),
                "500001");
    }

    @Test(dataProvider = "dataSources")
    public void verifyLeadingZero(
            String source) {

        Customer customer =
                TestDataManager.getCustomer(
                        source,
                        "secondCustomer");

        Assert.assertEquals(
                customer.getPostalCode(),
                "1234");
    }

    @Test(dataProvider = "dataSources")
    public void verifyEmptyFirstName(
            String source) {

        Customer customer =
                TestDataManager.getCustomer(
                        source,
                        "missingFirstName");

        Assert.assertEquals(
                customer.getFirstName(),
                "");
    }

    @Test(
            dataProvider = "dataSources",
            expectedExceptions =
                    IllegalArgumentException.class
    )
    public void verifyInvalidDataKey(
            String source) {

        TestDataManager.getCustomer(
                source,
                "invalidCustomer");
    }

    @Test(
            expectedExceptions =
                    IllegalArgumentException.class
    )
    public void verifyUnsupportedSource() {

        TestDataManager.getCustomer(
                "XML",
                "validCustomer");
    }
}
