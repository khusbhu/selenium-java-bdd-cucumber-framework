package com.automation.pages;

import com.automation.utils.ConfigReader;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class LoginPage extends BasePage {

    private final By usernameField =
            By.id("user-name");

    private final By passwordField =
            By.id("password");

    private final By loginButton =
            By.id("login-button");

    private final By errorMessage =
            By.cssSelector("[data-test='error']");

    private static final Logger logger =
            LogManager.getLogger(LoginPage.class);

    public LoginPage(WebDriver driver) {

        super(driver);
    }

    public void openLoginPage() {

        logger.info("Navigating to application login page");

        driver.get(
                ConfigReader.getProperty("base.url"));
    }

    public void enterUsername(String username) {

        type(usernameField, username);
    }

    public void enterPassword(String password) {

        type(passwordField, password);
    }

    public void clickLoginButton() {

        click(loginButton);
    }

    public String getLoginErrorMessage() {

        return getText(errorMessage);
    }

    public void login(
            String username, String password) {

        logger.info("Performing login operation");

        enterUsername(username);

        enterPassword(password);

        clickLoginButton();

        logger.debug("Login form submitted");
    }
}
