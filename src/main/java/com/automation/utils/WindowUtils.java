
package com.automation.utils;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.NoSuchWindowException;

import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.HashSet;
import java.util.Set;

public class WindowUtils {

    private static final Logger logger =
            LogManager.getLogger(WindowUtils.class);

    private final WebDriver driver;
    private final WebDriverWait wait;

    public WindowUtils(WebDriver driver) {

        this.driver = driver;

        this.wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(
                        ConfigReader.getIntProperty(
                                "explicit.wait")));
    }

    public String getCurrentWindowHandle() {

        return driver.getWindowHandle();
    }

    public Set<String> getAllWindowHandles() {

        return new HashSet<>(
                driver.getWindowHandles());
    }

    public void switchToWindow(String handle) {

        logger.info("Switching to window: {}", handle);

        driver.switchTo().window(handle);
    }

    public String switchToNewWindow(
            Set<String> existingHandles) {

        String newHandle = wait.until(webDriver -> {

            Set<String> newHandles =
                    new HashSet<>(
                            webDriver.getWindowHandles());

            newHandles.removeAll(existingHandles);

            if (newHandles.size() > 1) {

                throw new IllegalStateException(
                        "Multiple new windows detected");
            }

            return newHandles.size() == 1
                    ? newHandles.iterator().next()
                    : null;
        });

        switchToWindow(newHandle);

        return newHandle;
    }

    public void switchToWindowByTitle(
            String expectedTitle) {

        String originalHandle =
                getCurrentWindowHandle();

        try {

            wait.until(webDriver -> {

                for (String handle :
                        webDriver.getWindowHandles()) {

                    try {

                        webDriver.switchTo().window(handle);

                        if (expectedTitle.equals(
                                webDriver.getTitle())) {

                            return true;
                        }

                    } catch (NoSuchWindowException ignored) {

                        // Window closed while checking
                    }
                }

                return false;
            });

        } catch (RuntimeException e) {

            if (driver.getWindowHandles()
                    .contains(originalHandle)) {

                driver.switchTo().window(originalHandle);
            }

            throw e;
        }
    }

    public void openNewTab() {

        driver.switchTo().newWindow(WindowType.TAB);
    }

    public void openNewBrowserWindow() {

        driver.switchTo().newWindow(WindowType.WINDOW);
    }

    public void closeCurrentWindowAndSwitch(
            String parentHandle) {

        if (getCurrentWindowHandle()
                .equals(parentHandle)) {

            throw new IllegalStateException(
                    "Current window is the parent window");
        }

        if (!driver.getWindowHandles()
                .contains(parentHandle)) {

            throw new NoSuchWindowException(
                    "Parent window no longer exists");
        }

        driver.close();

        switchToWindow(parentHandle);
    }

    public int getWindowCount() {

        return driver.getWindowHandles().size();
    }
}
