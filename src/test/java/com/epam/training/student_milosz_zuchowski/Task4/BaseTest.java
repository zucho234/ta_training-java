package com.epam.training.student_milosz_zuchowski.Task4;

import com.epam.training.student_milosz_zuchowski.Task4.config.ConfigurationManager;
import com.epam.training.student_milosz_zuchowski.Task4.driver.BrowserFactory;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.AfterTestExecutionCallback;
import org.junit.jupiter.api.extension.RegisterExtension;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import io.qameta.allure.Allure;
import java.io.ByteArrayInputStream;

public abstract class BaseTest {

    protected WebDriver driver;
    protected static final Logger log = LogManager.getLogger(BaseTest.class);

    @RegisterExtension
    final AfterTestExecutionCallback screenshotOnFailure = context -> {
        if (context.getExecutionException().isPresent() && driver != null) {
            String name = context.getRequiredTestMethod().getName();
            log.error("Test failed: {} - {}", name, context.getExecutionException().get().getMessage());
            takeScreenshot(name);
        }
    };

    @BeforeEach
    public void setUp() {
        driver = BrowserFactory.createDriver();
        log.info("Driver started, browser={}", ConfigurationManager.getInstance().getBrowser());
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            log.info("Closing driver");
            driver.quit();
        }
    }

    private void takeScreenshot(String testName) {
        File folder = ConfigurationManager.getInstance().getScreenshotDir();
        if (!folder.exists()) {
            folder.mkdirs();
        }

        String stamp = new SimpleDateFormat("yyyyMMdd-HHmmss").format(new Date());
        File dest = new File(folder, testName + "-" + stamp + ".png");
        try {
            byte[] png = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
            Files.write(dest.toPath(), png);
            Allure.addAttachment(testName, "image/png", new ByteArrayInputStream(png), "png");
            log.info("Screenshot saved: {}", dest.getAbsolutePath());
        } catch (IOException e) {
            log.error("Could not save screenshot", e);
        }
    }
}
