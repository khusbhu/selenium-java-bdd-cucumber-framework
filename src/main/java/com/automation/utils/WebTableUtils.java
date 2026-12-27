
package com.automation.utils;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.NoSuchElementException;

import java.util.ArrayList;
import java.util.List;

public class WebTableUtils {

    private final WaitUtils waitUtils;

    public WebTableUtils(WebDriver driver) {

        this.waitUtils = new WaitUtils(driver);
    }

    private WebElement getTable(By tableLocator) {

        return waitUtils.waitForVisibility(
                tableLocator);
    }

    public List<String> getHeaders(By tableLocator) {

        List<WebElement> headers =
                getTable(tableLocator)
                        .findElements(
                                By.cssSelector("thead th"));

        List<String> values = new ArrayList<>();

        for (WebElement header : headers) {

            values.add(header.getText().trim());
        }

        return values;
    }

    public int getRowCount(By tableLocator) {

        return getTable(tableLocator)
                .findElements(
                        By.cssSelector("tbody tr"))
                .size();
    }

    public int getColumnCount(By tableLocator) {

        return getHeaders(tableLocator).size();
    }

    public int getColumnIndex(
            By tableLocator,
            String columnName) {

        List<String> headers =
                getHeaders(tableLocator);

        for (int index = 0;
             index < headers.size();
             index++) {

            if (headers.get(index)
                    .equalsIgnoreCase(columnName)) {

                return index;
            }
        }

        throw new NoSuchElementException(
                "Table column not found: "
                        + columnName);
    }

    public List<String> getColumnValues(
            By tableLocator,
            String columnName) {

        int columnIndex =
                getColumnIndex(
                        tableLocator,
                        columnName);

        List<String> values = new ArrayList<>();

        List<WebElement> rows =
                getTable(tableLocator)
                        .findElements(
                                By.cssSelector("tbody tr"));

        for (WebElement row : rows) {

            List<WebElement> cells =
                    row.findElements(By.tagName("td"));

            values.add(
                    cells.get(columnIndex).getText());
        }

        return values;
    }

    public String getCellValue(
            By tableLocator,
            String searchColumn,
            String searchValue,
            String targetColumn) {

        int searchIndex =
                getColumnIndex(
                        tableLocator,
                        searchColumn);

        int targetIndex =
                getColumnIndex(
                        tableLocator,
                        targetColumn);

        List<WebElement> rows =
                getTable(tableLocator)
                        .findElements(
                                By.cssSelector("tbody tr"));

        String matchedValue = null;

        for (WebElement row : rows) {

            List<WebElement> cells =
                    row.findElements(By.tagName("td"));

            if (cells.get(searchIndex)
                    .getText()
                    .equals(searchValue)) {

                if (matchedValue != null) {

                    throw new IllegalStateException(
                            "Multiple matching rows: "
                                    + searchValue);
                }

                matchedValue =
                        cells.get(targetIndex).getText();
            }
        }

        if (matchedValue == null) {

            throw new NoSuchElementException(
                    "Table row not found: "
                            + searchValue);
        }

        return matchedValue;
    }

    public List<List<String>> getAllTableData(
            By tableLocator) {

        List<List<String>> tableData =
                new ArrayList<>();

        List<WebElement> rows =
                getTable(tableLocator)
                        .findElements(
                                By.cssSelector("tbody tr"));

        for (WebElement row : rows) {

            List<String> rowData =
                    new ArrayList<>();

            for (WebElement cell :
                    row.findElements(By.tagName("td"))) {

                rowData.add(cell.getText());
            }

            tableData.add(rowData);
        }

        return tableData;
    }
}
