package com.automation.pages;

import com.automation.utils.ActionsUtils;
import com.automation.utils.AlertUtils;
import com.automation.utils.FrameUtils;
import com.automation.utils.WindowUtils;
import com.automation.utils.FileUtils;
import com.automation.utils.WebTableUtils;
import com.automation.utils.ShadowDomUtils;
import com.automation.utils.FluentWaitUtils;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;

import java.nio.file.Path;
import java.util.List;
import java.util.Set;

public class AdvancedInteractionsPage
        extends BasePage {

    private static final String BASE_URL =
            "https://the-internet.herokuapp.com/";

    private final ActionsUtils actionsUtils;
    private final AlertUtils alertUtils;
    private final FrameUtils frameUtils;
    private final WindowUtils windowUtils;
    private final FileUtils fileUtils;
    private final WebTableUtils tableUtils;
    private final ShadowDomUtils shadowDomUtils;
    private final FluentWaitUtils fluentWaitUtils;

    private final By firstUserImage =
            By.cssSelector(".figure:nth-of-type(1) img");

    private final By firstUserCaption =
            By.cssSelector(
                    ".figure:nth-of-type(1) .figcaption");

    private final By simpleAlertButton =
            By.xpath("//button[text()='Click for JS Alert']");

    private final By confirmAlertButton =
            By.xpath("//button[text()='Click for JS Confirm']");

    private final By promptAlertButton =
            By.xpath("//button[text()='Click for JS Prompt']");

    private final By alertResult =
            By.id("result");

    private final By contextMenu =
            By.id("hot-spot");

    private final By newWindowLink =
            By.linkText("Click Here");

    private final By pageHeading =
            By.tagName("h3");

    private final By fileUploadInput =
            By.id("file-upload");

    private final By uploadButton =
            By.id("file-submit");

    private final By uploadedFileName =
            By.id("uploaded-files");

    private final By customerTable =
            By.id("table1");

    private final By dynamicStartButton =
            By.cssSelector("#start button");

    private final By dynamicResult =
            By.cssSelector("#finish h4");

    private final By keyInput =
            By.id("target");

    private final By keyResult =
            By.id("result");

    private final By dragSource =
            By.id("column-a");

    private final By dragTarget =
            By.id("column-b");

    private String parentWindow;

    public AdvancedInteractionsPage(
            WebDriver driver) {

        super(driver);

        actionsUtils = new ActionsUtils(driver);
        alertUtils = new AlertUtils(driver);
        frameUtils = new FrameUtils(driver);
        windowUtils = new WindowUtils(driver);
        fileUtils = new FileUtils(driver);
        tableUtils = new WebTableUtils(driver);
        shadowDomUtils = new ShadowDomUtils(driver);
        fluentWaitUtils = new FluentWaitUtils(driver);
    }

    public void openPracticePage(String pagePath) {

        navigateTo(BASE_URL + pagePath);
    }

    // Mouse hover

    public void hoverOverFirstUser() {

        actionsUtils.hover(firstUserImage);
    }

    public String getFirstUserCaption() {

        return getText(firstUserCaption);
    }

    // JavaScript alerts

    public void openSimpleAlert() {

        click(simpleAlertButton);
    }

    public void openConfirmationAlert() {

        click(confirmAlertButton);
    }

    public void openPromptAlert() {

        click(promptAlertButton);
    }

    public String getAlertText() {

        return alertUtils.getAlertText();
    }

    public void acceptAlert() {

        alertUtils.acceptAlert();
    }

    public void dismissAlert() {

        alertUtils.dismissAlert();
    }

    public void enterPromptText(String text) {

        alertUtils.enterTextAndAccept(text);
    }

    public String getAlertResult() {

        return getText(alertResult);
    }

    // Context menu

    public void rightClickContextMenu() {

        actionsUtils.rightClick(contextMenu);
    }

    // Frames

    public String getNestedFrameText(
            String frameName) {

        frameUtils.switchToDefaultContent();

        try {

            if ("frame-bottom".equals(frameName)) {

                frameUtils.switchToFrame(
                        "frame-bottom");

            } else {

                frameUtils.switchToNestedFrames(
                        By.name("frame-top"),
                        By.name(frameName));
            }

            return getText(By.tagName("body")).trim();

        } finally {

            frameUtils.switchToDefaultContent();
        }
    }

    // Windows

    public void openAndSwitchToNewWindow() {

        parentWindow =
                windowUtils.getCurrentWindowHandle();

        Set<String> existingHandles =
                windowUtils.getAllWindowHandles();

        click(newWindowLink);

        windowUtils.switchToNewWindow(
                existingHandles);
    }

    public String getPageHeading() {

        return getText(pageHeading);
    }

    public int getWindowCount() {

        return windowUtils.getWindowCount();
    }

    public void closeChildWindow() {

        if (parentWindow == null) {

            throw new IllegalStateException(
                    "Parent window was not recorded");
        }

        windowUtils.closeCurrentWindowAndSwitch(
                parentWindow);
    }

    // File upload

    public void uploadSampleFile() {

        Path filePath =
                fileUtils.copyResourceToTemporaryFile(
                        "testdata/sample-upload.txt");

        try {

            fileUtils.uploadFile(
                    fileUploadInput,
                    filePath);

            click(uploadButton);

            waitUtils.waitForVisibility(
                    uploadedFileName);

        } finally {

            fileUtils.deleteFile(filePath);

            fileUtils.deleteFile(
                    filePath.getParent());
        }
    }

    public String getUploadedFileName() {

        return getText(uploadedFileName);
    }

    // Web tables

    public int getTableRowCount() {

        return tableUtils.getRowCount(
                customerTable);
    }

    public int getTableColumnCount() {

        return tableUtils.getColumnCount(
                customerTable);
    }

    public String getCustomerTableValue(
            String searchColumn,
            String searchValue,
            String targetColumn) {

        return tableUtils.getCellValue(
                customerTable,
                searchColumn,
                searchValue,
                targetColumn);
    }

    public List<String> getTableColumnValues(
            String columnName) {

        return tableUtils.getColumnValues(
                customerTable,
                columnName);
    }

    // Dynamic loading

    public void startDynamicLoading() {

        click(dynamicStartButton);
    }

    public String getDynamicLoadingResult() {

        return fluentWaitUtils.waitForNonEmptyText(
                dynamicResult,
                15,
                500);
    }

    // Keyboard interactions

    public void pressEnterKey() {

        click(keyInput);

        actionsUtils.pressKey(Keys.ENTER);
    }

    public String getKeyResult() {

        return getText(keyResult);
    }

    // Drag and drop

    public void dragColumnAToColumnB() {

        actionsUtils.dragAndDrop(
                dragSource,
                dragTarget);
    }

    public String getFirstColumnHeading() {

        return getText(
                By.cssSelector("#column-a header"));
    }

    // Shadow DOM practice

    public String getShadowParagraphText() {

        return shadowDomUtils.getShadowElementText(
                By.cssSelector("my-paragraph"),
                By.cssSelector("p"));
    }
}
