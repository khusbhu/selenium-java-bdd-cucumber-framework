
package com.automation.utils;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import org.openqa.selenium.support.ui.FluentWait;

import java.io.IOException;
import java.io.InputStream;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

import java.time.Duration;

import java.util.stream.Stream;

public class FileUtils {

    private static final Logger logger =
            LogManager.getLogger(FileUtils.class);

    private final WaitUtils waitUtils;

    public FileUtils(WebDriver driver) {

        this.waitUtils = new WaitUtils(driver);
    }

    public void uploadFile(
            By locator,
            Path filePath) {

        Path absolutePath =
                filePath.toAbsolutePath().normalize();

        if (!Files.isRegularFile(absolutePath)) {

            throw new IllegalArgumentException(
                    "Upload file not found: "
                            + absolutePath);
        }

        logger.info("Uploading file: {}",
                absolutePath.getFileName());

        waitUtils.waitForPresence(locator)
                .sendKeys(absolutePath.toString());
    }

    public Path copyResourceToTemporaryFile(
            String resourcePath) {

        try (InputStream inputStream =
                     FileUtils.class
                             .getClassLoader()
                             .getResourceAsStream(
                                     resourcePath)) {

            if (inputStream == null) {

                throw new IllegalArgumentException(
                        "Resource not found: "
                                + resourcePath);
            }

            String fileName =
                    Path.of(resourcePath)
                            .getFileName()
                            .toString();

            Path directory =
                    Files.createTempDirectory(
                            "selenium-upload-");

            Path destination =
                    directory.resolve(fileName);

            Files.copy(
                    inputStream,
                    destination,
                    StandardCopyOption.REPLACE_EXISTING);

            return destination;

        } catch (IOException e) {

            throw new IllegalStateException(
                    "Unable to prepare upload file", e);
        }
    }

    public Path waitForDownload(
            Path downloadDirectory,
            String fileName,
            int timeoutSeconds) {

        Path directory =
                downloadDirectory
                        .toAbsolutePath()
                        .normalize();

        Path expectedFile =
                directory.resolve(fileName);

        FluentWait<Path> wait =
                new FluentWait<>(expectedFile)
                        .withTimeout(
                                Duration.ofSeconds(
                                        timeoutSeconds))
                        .pollingEvery(
                                Duration.ofMillis(500));

        return wait.until(path -> {

            if (!Files.isRegularFile(path)) {

                return null;
            }

            try (Stream<Path> files =
                         Files.list(directory)) {

                boolean partialDownload =
                        files.anyMatch(file -> {

                            String name = file
                                    .getFileName()
                                    .toString();

                            return name.endsWith(".crdownload")
                                    || name.endsWith(".part")
                                    || name.endsWith(".tmp");
                        });

                if (!partialDownload
                        && Files.size(path) > 0) {

                    logger.info(
                            "Downloaded file found: {}",
                            path);

                    return path;
                }

                return null;

            } catch (IOException e) {

                throw new IllegalStateException(
                        "Unable to inspect download", e);
            }
        });
    }

    public boolean isFilePresent(Path filePath) {

        return Files.isRegularFile(filePath);
    }

    public long getFileSize(Path filePath) {

        try {

            return Files.size(filePath);

        } catch (IOException e) {

            throw new IllegalStateException(
                    "Unable to retrieve file size", e);
        }
    }

    public String readTextFile(Path filePath) {

        try {

            return Files.readString(filePath);

        } catch (IOException e) {

            throw new IllegalStateException(
                    "Unable to read file", e);
        }
    }

    public void deleteFile(Path filePath) {

        try {

            Files.deleteIfExists(filePath);

        } catch (IOException e) {

            throw new IllegalStateException(
                    "Unable to delete file", e);
        }
    }
}
