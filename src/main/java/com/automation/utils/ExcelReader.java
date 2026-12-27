package com.automation.utils;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.apache.poi.ss.usermodel.DataFormatter;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.InputStream;
import java.io.IOException;

import java.util.LinkedHashMap;
import java.util.Map;

public final class ExcelReader {

    private static final Logger logger =
            LogManager.getLogger(ExcelReader.class);

    private ExcelReader() {

        // Prevent instantiation
    }

    public static Map<String, String> readRowByKey(
            String filePath,
            String sheetName,
            String dataKey) {

        logger.info(
                "Reading Excel: {} | Sheet: {} | Key: {}",
                filePath, sheetName, dataKey);

        try (InputStream inputStream =
                     openResource(filePath);

             Workbook workbook =
                     WorkbookFactory.create(inputStream)) {

            Sheet sheet =
                    workbook.getSheet(sheetName);

            if (sheet == null) {

                throw new IllegalArgumentException(
                        "Excel sheet not found: "
                                + sheetName);
            }

            DataFormatter formatter =
                    new DataFormatter();

            Row headerRow = sheet.getRow(0);

            if (headerRow == null) {

                throw new IllegalArgumentException(
                        "Excel header row is missing");
            }

            Map<String, Integer> headers =
                    new LinkedHashMap<>();

            for (int column = 0;
                 column < headerRow.getLastCellNum();
                 column++) {

                String header = getCellValue(
                        headerRow,
                        column,
                        formatter);

                if (header.isBlank()) {

                    throw new IllegalArgumentException(
                            "Blank Excel header at column "
                                    + column);
                }

                if (headers.put(header, column) != null) {

                    throw new IllegalArgumentException(
                            "Duplicate Excel header: "
                                    + header);
                }
            }

            Integer keyColumn =
                    headers.get("dataKey");

            if (keyColumn == null) {

                throw new IllegalArgumentException(
                        "dataKey column is missing");
            }

            Map<String, String> matchedData = null;

            for (int rowIndex = 1;
                 rowIndex <= sheet.getLastRowNum();
                 rowIndex++) {

                Row row = sheet.getRow(rowIndex);

                if (row == null) {

                    continue;
                }

                String actualKey = getCellValue(
                        row,
                        keyColumn,
                        formatter);

                if (actualKey.equals(dataKey)) {

                    if (matchedData != null) {

                        throw new IllegalArgumentException(
                                "Duplicate Excel data key: "
                                        + dataKey);
                    }

                    matchedData =
                            new LinkedHashMap<>();

                    for (Map.Entry<String, Integer> entry
                            : headers.entrySet()) {

                        String value = getCellValue(
                                row,
                                entry.getValue(),
                                formatter);

                        matchedData.put(
                                entry.getKey(),
                                value);
                    }
                }
            }

            if (matchedData == null) {

                throw new IllegalArgumentException(
                        "Excel data key not found: "
                                + dataKey);
            }

            return matchedData;

        } catch (IOException e) {

            throw new IllegalStateException(
                    "Unable to read Excel file: "
                            + filePath,
                    e);
        }
    }

    private static String getCellValue(
            Row row,
            int column,
            DataFormatter formatter) {

        Cell cell = row.getCell(
                column,
                Row.MissingCellPolicy
                        .RETURN_BLANK_AS_NULL);

        if (cell == null) {

            return "";
        }

        return formatter.formatCellValue(cell);
    }

    private static InputStream openResource(
            String filePath) {

        InputStream inputStream =
                ExcelReader.class
                        .getClassLoader()
                        .getResourceAsStream(filePath);

        if (inputStream == null) {

            throw new IllegalArgumentException(
                    "Excel resource not found: "
                            + filePath);
        }

        return inputStream;
    }
}
