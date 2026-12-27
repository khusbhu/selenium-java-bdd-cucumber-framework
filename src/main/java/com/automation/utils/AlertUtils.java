package com.automation.utils;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;

public class AlertUtils {

    private static final Logger logger =
            LogManager.getLogger(AlertUtils.class);

    private final WaitUtils waitUtils;

    public AlertUtils(WebDriver driver) {

        this.waitUtils = new WaitUtils(driver);
    }

    public Alert getAlert() {

        return waitUtils.waitForAlert();
    }

    public String getAlertText() {

        String text = getAlert().getText();

        logger.debug("Alert text: {}", text);

        return text;
    }

    public void acceptAlert() {

        logger.info("Accepting alert");

        getAlert().accept();
    }

    public void dismissAlert() {

        logger.info("Dismissing alert");

        getAlert().dismiss();
    }

    public void enterTextAndAccept(String text) {

        logger.info("Entering prompt text");

        Alert alert = getAlert();

        alert.sendKeys(text);

        alert.accept();
    }
}
