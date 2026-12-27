package com.automation.utils;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.io.IOException;

import java.nio.charset.StandardCharsets;

import java.util.LinkedHashMap;
import java.util.Map;

public final class CsvReader {

    private static final Logger logger =
            LogManager.getLogger(CsvReader.class);

    private CsvReader() {

        // Prevent instantiation
    }

    public static Map<String, String> readRowByKey(
            String filePath,
            String dataKey) {

        logger.info(
                "Reading CSV: {} | Key: {}",
                filePath, dataKey);

        CSVFormat format = CSVFormat.DEFAULT
                .builder()
                .setHeader()
                .setSkipHeaderRecord(true)
                .setIgnoreEmptyLines(true)
                .setTrim(true)
                .get();

        try (InputStream inputStream =
                     openResource(filePath);

             Reader reader =
                     new InputStreamReader(
                             inputStream,
                             StandardCharsets.UTF_8);

             CSVParser parser =
                     format.parse(reader)) {

            if (!parser.getHeaderMap()
                    .containsKey("dataKey")) {

                throw new IllegalArgumentException(
                        "CSV dataKey column is missing");
            }

            Map<String, String> matchedData = null;

            for (CSVRecord record : parser) {

                if (!record.isConsistent()) {

                    throw new IllegalArgumentException(
                            "Invalid CSV row: "
                                    + record.getRecordNumber());
                }

                if (record.get("dataKey")
                        .equals(dataKey)) {

                    if (matchedData != null) {

                        throw new IllegalArgumentException(
                                "Duplicate CSV data key: "
                                        + dataKey);
                    }

                    matchedData =
                            new LinkedHashMap<>(
                                    record.toMap());
                }
            }

            if (matchedData == null) {

                throw new IllegalArgumentException(
                        "CSV data key not found: "
                                + dataKey);
            }

            return matchedData;

        } catch (IOException e) {

            throw new IllegalStateException(
                    "Unable to read CSV file: "
                            + filePath,
                    e);
        }
    }

    private static InputStream openResource(
            String filePath) {

        InputStream inputStream =
                CsvReader.class
                        .getClassLoader()
                        .getResourceAsStream(filePath);

        if (inputStream == null) {

            throw new IllegalArgumentException(
                    "CSV resource not found: "
                            + filePath);
        }

        return inputStream;
    }
}
