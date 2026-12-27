
package com.automation.hooks;

import com.automation.context.ScenarioContext;
import com.automation.utils.ScreenshotUtils;

import io.cucumber.java.Before;
import io.cucumber.java.After;
import io.cucumber.java.Scenario;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.ThreadContext;

import org.openqa.selenium.WebDriver;

import java.nio.file.Path;

public class Hooks {

    private static final Logger logger =
            LogManager.getLogger(Hooks.class);

    private final ScenarioContext context;

    public Hooks(ScenarioContext context) {

        this.context = context;
    }

    @Before
    public void setUp(Scenario scenario) {

        ThreadContext.put(
                "scenario", scenario.getName());

        logger.info(
                "========================================");

        logger.info(
                "Starting scenario: {}",
                scenario.getName());

        logger.info(
                "Thread name: {}",
                Thread.currentThread().getName());

        logger.info(
                "Thread ID: {}",
                Thread.currentThread().threadId());

        logger.debug(
                "Scenario tags: {}",
                scenario.getSourceTagNames());

        try {

            context.initializeScenario();

            logger.info(
                    "Download directory: {}",
                    context.getDownloadDirectory());

        } catch (RuntimeException e) {

            logger.error(
                    "Scenario initialization failed", e);

            throw e;
        }
    }

    @After
    public void tearDown(Scenario scenario) {

        try {

            if (scenario.isFailed()) {

                logger.error(
                        "Scenario failed: {}",
                        scenario.getName());

                captureFailureScreenshot(scenario);
            }

        } finally {

            try {

                context.closeScenario();

            } catch (RuntimeException e) {

                logger.error(
                        "Browser cleanup failed", e);

                throw e;

            } finally {

                logger.info(
                        "Scenario status: {} | {}",
                        scenario.getName(),
                        scenario.getStatus());

                logger.info(
                        "Completed on thread: {}",
                        Thread.currentThread().getName());

                logger.info(
                        "========================================");

                ThreadContext.remove("scenario");
            }
        }
    }

    private void captureFailureScreenshot(
            Scenario scenario) {

        if (!context.getDriverFactory()
                .isDriverInitialized()) {

            logger.warn(
                    "Screenshot skipped: Driver unavailable");

            return;
        }

        try {

            WebDriver driver =
                    context.getDriverFactory()
                            .getDriver();

            byte[] screenshot =
                    ScreenshotUtils.captureScreenshot(
                            driver);

            scenario.attach(
                    screenshot,
                    "image/png",
                    "Failure Screenshot");

            String screenshotName =
                    scenario.getName()
                            + "_thread_"
                            + Thread.currentThread()
                            .threadId();

            Path screenshotPath =
                    ScreenshotUtils.saveScreenshot(
                            screenshot,
                            screenshotName);

            logger.info(
                    "Screenshot saved: {}",
                    screenshotPath);

            scenario.log(
                    "Screenshot saved at: "
                            + screenshotPath);

        } catch (Exception e) {

            logger.warn(
                    "Unable to capture screenshot", e);

            scenario.log(
                    "Screenshot operation failed: "
                            + e.getMessage());
        }
    }
}
