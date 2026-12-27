
package com.automation.factory;

import com.automation.utils.ConfigReader;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;

import java.io.IOException;

import java.nio.file.Files;
import java.nio.file.Path;

import java.time.Duration;

import java.util.HashMap;
import java.util.Map;
import java.util.Locale;
import java.util.UUID;

public class DriverFactory {

    private static final Logger logger =
            LogManager.getLogger(DriverFactory.class);

    private WebDriver driver;

    private Path downloadDirectory;

    public WebDriver initDriver() {

        if (driver != null) {

            throw new IllegalStateException(
                    "WebDriver is already initialized");
        }

        String browser =
                ConfigReader.getProperty("browser")
                        .toLowerCase(Locale.ROOT);

        boolean headless =
                ConfigReader.getBooleanProperty("headless");

        logger.info(
                "Initializing browser: {} | Thread: {}",
                browser,
                Thread.currentThread().getName());

        downloadDirectory =
                createDownloadDirectory();

        try {

            switch (browser) {

                case "chrome":

                    driver = createChromeDriver(headless);
                    break;

                case "firefox":

                    driver = createFirefoxDriver(headless);
                    break;

                case "edge":

                    driver = createEdgeDriver(headless);
                    break;

                default:

                    throw new IllegalArgumentException(
                            "Unsupported browser: " + browser);
            }

            configureBrowser(headless);

            logger.info(
                    "Browser initialized successfully | Thread: {}",
                    Thread.currentThread().getName());

            return driver;

        } catch (RuntimeException e) {

            logger.error(
                    "Browser initialization failed", e);

            try {

                quitDriver();

            } catch (RuntimeException cleanupError) {

                e.addSuppressed(cleanupError);
            }

            throw e;
        }
    }

    private WebDriver createChromeDriver(
            boolean headless) {

        ChromeOptions options =
                new ChromeOptions();

        if (headless) {

            options.addArguments("--headless=new");
        }

        options.addArguments(
                "--disable-notifications");

        options.setExperimentalOption(
                "prefs",
                getChromiumDownloadPreferences());

        return new ChromeDriver(options);
    }

    private WebDriver createFirefoxDriver(
            boolean headless) {

        FirefoxOptions options =
                new FirefoxOptions();

        if (headless) {

            options.addArguments("-headless");
        }

        options.addPreference(
                "browser.download.folderList", 2);

        options.addPreference(
                "browser.download.dir",
                downloadDirectory.toString());

        options.addPreference(
                "browser.download.useDownloadDir", true);

        options.addPreference(
                "browser.helperApps.neverAsk.saveToDisk",
                "application/pdf,"
                        + "application/octet-stream,"
                        + "text/plain,"
                        + "text/csv,"
                        + "application/zip,"
                        + "application/vnd.openxmlformats-"
                        + "officedocument.spreadsheetml.sheet");

        options.addPreference(
                "pdfjs.disabled", true);

        return new FirefoxDriver(options);
    }

    private WebDriver createEdgeDriver(
            boolean headless) {

        EdgeOptions options =
                new EdgeOptions();

        if (headless) {

            options.addArguments("--headless=new");
        }

        options.addArguments(
                "--disable-notifications");

        options.setExperimentalOption(
                "prefs",
                getChromiumDownloadPreferences());

        return new EdgeDriver(options);
    }

    private Map<String, Object>
    getChromiumDownloadPreferences() {

        Map<String, Object> preferences =
                new HashMap<>();

        preferences.put(
                "download.default_directory",
                downloadDirectory.toString());

        preferences.put(
                "download.prompt_for_download",
                false);

        preferences.put(
                "download.directory_upgrade",
                true);

        preferences.put(
                "plugins.always_open_pdf_externally",
                true);

        return preferences;
    }

    private Path createDownloadDirectory() {

        String directoryName =
                "session-" + UUID.randomUUID();

        Path directory = Path.of(
                        ConfigReader.getProperty(
                                "download.directory"),
                        directoryName)
                .toAbsolutePath()
                .normalize();

        try {

            Files.createDirectories(directory);

            logger.info(
                    "Download directory: {}", directory);

            return directory;

        } catch (IOException e) {

            throw new IllegalStateException(
                    "Unable to create download directory",
                    e);
        }
    }

    private void configureBrowser(boolean headless) {

        driver.manage()
                .timeouts()
                .implicitlyWait(Duration.ZERO);

        driver.manage()
                .timeouts()
                .pageLoadTimeout(
                        Duration.ofSeconds(
                                ConfigReader.getIntProperty(
                                        "page.load.timeout")));

        if (headless) {

            driver.manage()
                    .window()
                    .setSize(new Dimension(1920, 1080));

        } else {

            driver.manage()
                    .window()
                    .maximize();
        }
    }

    public WebDriver getDriver() {

        if (driver == null) {

            throw new IllegalStateException(
                    "WebDriver is not initialized");
        }

        return driver;
    }

    public Path getDownloadDirectory() {

        if (downloadDirectory == null) {

            throw new IllegalStateException(
                    "Download directory is not initialized");
        }

        return downloadDirectory;
    }

    public boolean isDriverInitialized() {

        return driver != null;
    }

    public void quitDriver() {

        try {

            if (driver != null) {

                logger.info(
                        "Closing browser | Thread: {}",
                        Thread.currentThread().getName());

                driver.quit();
            }

        } finally {

            driver = null;

            downloadDirectory = null;
        }
    }
}
