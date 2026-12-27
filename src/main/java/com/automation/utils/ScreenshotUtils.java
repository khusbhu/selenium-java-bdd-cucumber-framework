
package com.automation.utils;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.IOException;

import java.nio.file.Files;
import java.nio.file.Path;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import java.util.UUID;

public final class ScreenshotUtils {

    private ScreenshotUtils() {
    }

    public static byte[] captureScreenshot(
            WebDriver driver) {

        TakesScreenshot screenshot =
                (TakesScreenshot) driver;

        return screenshot.getScreenshotAs(
                OutputType.BYTES);
    }

    public static Path saveScreenshot(
            byte[] screenshot,
            String scenarioName)
            throws IOException {

        String timestamp =
                LocalDateTime.now().format(
                        DateTimeFormatter.ofPattern(
                                "yyyyMMdd_HHmmss_SSS"));

        String safeName =
                scenarioName.replaceAll(
                        "[^a-zA-Z0-9_-]", "_");

        String uniqueId =
                UUID.randomUUID().toString();

        String fileName =
                safeName + "_" +
                        timestamp + "_" +
                        uniqueId + ".png";

        Path directory =
                Path.of("target", "screenshots");

        Files.createDirectories(directory);

        Path screenshotPath =
                directory.resolve(fileName);

        return Files.write(
                screenshotPath, screenshot);
    }
}
