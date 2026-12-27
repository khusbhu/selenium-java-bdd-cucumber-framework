package com.automation.context;

import com.automation.factory.DriverFactory;
import com.automation.managers.PageObjectManager;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.math.BigDecimal;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.HashMap;

public class ScenarioContext {

    private static final Logger logger =
            LogManager.getLogger(ScenarioContext.class);

    private final DriverFactory driverFactory;

    private PageObjectManager pageObjectManager;

    private final Map<String, Object> testData =
            new HashMap<>();

    private final Map<String, BigDecimal> selectedProducts =
            new LinkedHashMap<>();

    public ScenarioContext() {

        driverFactory = new DriverFactory();
    }

    public void initializeScenario() {

        if (driverFactory.isDriverInitialized()) {

            throw new IllegalStateException(
                    "Scenario is already initialized");
        }

        clearTestData();
        clearSelectedProducts();

        driverFactory.initDriver();

        pageObjectManager =
                new PageObjectManager(
                        driverFactory.getDriver());

        logger.info(
                "Scenario context initialized | Thread: {}",
                Thread.currentThread().getName());
    }

    public DriverFactory getDriverFactory() {

        return driverFactory;
    }

    public PageObjectManager getPageObjectManager() {

        if (pageObjectManager == null) {

            throw new IllegalStateException(
                    "PageObjectManager is not initialized");
        }

        return pageObjectManager;
    }

    public Path getDownloadDirectory() {

        return driverFactory.getDownloadDirectory();
    }

    // Generic scenario test data management

    public void setTestData(String key, Object value) {

        testData.put(key, value);
    }

    public Object getTestData(String key) {

        return testData.get(key);
    }

    public boolean containsTestData(String key) {

        return testData.containsKey(key);
    }

    public void removeTestData(String key) {

        testData.remove(key);
    }

    public void clearTestData() {

        testData.clear();
    }

    // Selected product management

    public void addSelectedProduct(
            String productName,
            BigDecimal productPrice) {

        selectedProducts.put(
                productName,
                productPrice);
    }

    public void removeSelectedProduct(
            String productName) {

        selectedProducts.remove(productName);
    }

    public Map<String, BigDecimal> getSelectedProducts() {

        return new LinkedHashMap<>(selectedProducts);
    }

    public int getSelectedProductCount() {

        return selectedProducts.size();
    }

    public BigDecimal getSelectedProductsTotal() {

        return selectedProducts.values()
                .stream()
                .reduce(
                        BigDecimal.ZERO,
                        BigDecimal::add);
    }

    public void clearSelectedProducts() {

        selectedProducts.clear();
    }

    // Scenario cleanup

    public void closeScenario() {

        try {

            driverFactory.quitDriver();

        } finally {

            pageObjectManager = null;

            clearTestData();
            clearSelectedProducts();

            logger.info(
                    "Scenario context cleared | Thread: {}",
                    Thread.currentThread().getName());
        }
    }
}
