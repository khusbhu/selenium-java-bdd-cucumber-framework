
package com.automation.utils;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class JavaScriptUtils {

    private final JavascriptExecutor js;

    public JavaScriptUtils(WebDriver driver) {

        this.js = (JavascriptExecutor) driver;
    }

    public void scrollIntoView(WebElement element) {

        js.executeScript(
                "arguments[0].scrollIntoView(" +
                        "{block: 'center'});",
                element);
    }

    public void scrollToBottom() {

        js.executeScript(
                "window.scrollTo(" +
                        "0, document.body.scrollHeight);");
    }

    public void scrollToTop() {

        js.executeScript(
                "window.scrollTo(0, 0);");
    }

    public String getPageTitle() {

        return (String) js.executeScript(
                "return document.title;");
    }

    public String getDocumentReadyState() {

        return (String) js.executeScript(
                "return document.readyState;");
    }

    public void clickUsingJavaScript(
            WebElement element) {

        js.executeScript(
                "arguments[0].click();",
                element);
    }
}
