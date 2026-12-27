package com.automation.managers;

import com.automation.models.Customer;

import com.automation.utils.JsonReader;
import com.automation.utils.ExcelReader;
import com.automation.utils.CsvReader;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.Map;
import java.util.Locale;

public final class TestDataManager {

    private static final Logger logger =
            LogManager.getLogger(
                    TestDataManager.class);

    private static final String CUSTOMER_JSON =
            "testdata/customers.json";

    private static final String CUSTOMER_EXCEL =
            "testdata/customers.xlsx";

    private static final String CUSTOMER_CSV =
            "testdata/customers.csv";

    private static final String CUSTOMER_SHEET =
            "Customers";

    private TestDataManager() {

        // Prevent instantiation
    }

    public static Customer getCustomerFromJson(
            String dataKey) {

        Customer customer =
                JsonReader.readJsonByKey(
                        CUSTOMER_JSON,
                        dataKey,
                        Customer.class);

        return validateCustomer(customer);
    }

    public static Customer getCustomerFromExcel(
            String dataKey) {

        Map<String, String> data =
                ExcelReader.readRowByKey(
                        CUSTOMER_EXCEL,
                        CUSTOMER_SHEET,
                        dataKey);

        return convertToCustomer(data);
    }

    public static Customer getCustomerFromCsv(
            String dataKey) {

        Map<String, String> data =
                CsvReader.readRowByKey(
                        CUSTOMER_CSV,
                        dataKey);

        return convertToCustomer(data);
    }

    public static Customer getCustomer(
            String source,
            String dataKey) {

        logger.info(
                "Retrieving customer | Source: {} | Key: {}",
                source, dataKey);

        return switch (
                source.trim()
                        .toLowerCase(Locale.ROOT)) {

            case "json" ->
                    getCustomerFromJson(dataKey);

            case "excel" ->
                    getCustomerFromExcel(dataKey);

            case "csv" ->
                    getCustomerFromCsv(dataKey);

            default ->
                    throw new IllegalArgumentException(
                            "Unsupported data source: "
                                    + source);
        };
    }

    private static Customer convertToCustomer(
            Map<String, String> data) {

        Customer customer = new Customer(
                getRequiredField(data, "firstName"),
                getRequiredField(data, "lastName"),
                getRequiredField(data, "postalCode"));

        return validateCustomer(customer);
    }

    private static String getRequiredField(
            Map<String, String> data,
            String field) {

        if (!data.containsKey(field)
                || data.get(field) == null) {

            throw new IllegalArgumentException(
                    "Missing test data field: "
                            + field);
        }

        return data.get(field);
    }

    private static Customer validateCustomer(
            Customer customer) {

        if (customer == null
                || customer.getFirstName() == null
                || customer.getLastName() == null
                || customer.getPostalCode() == null) {

            throw new IllegalArgumentException(
                    "Customer test data contains "
                            + "missing or null fields");
        }

        return customer;
    }
}
