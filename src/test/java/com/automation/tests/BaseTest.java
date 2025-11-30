package com.automation.tests;

import com.automation.utils.DriverManager;
import com.automation.utils.ScreenshotUtils;
import io.appium.java_client.android.AndroidDriver;
import io.qameta.allure.Allure;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.lang.reflect.Method;

/**
 * Base Test Class
 * Handles driver setup/teardown and common test utilities.
 * 
 * Candidate: Marryam Khalid Mir
 * Date: November 30, 2025
 */
public class BaseTest {

    protected static final Logger logger = LoggerFactory.getLogger(BaseTest.class);
    protected AndroidDriver driver;

    @BeforeSuite(alwaysRun = true)
    public void beforeSuite() {
        logger.info("========================================");
        logger.info("Starting Test Suite Execution");
        logger.info("Candidate: Marryam Khalid Mir");
        logger.info("Date: November 30, 2025");
        logger.info("========================================");
        
        // Verify APK exists
        String apkPath = System.getProperty("user.dir") + "/Apk/app-debug.apk";
        File apkFile = new File(apkPath);
        if (apkFile.exists()) {
            logger.info("APK found: {}", apkFile.getAbsolutePath());
            logger.info("APK size: {} bytes", apkFile.length());
        } else {
            logger.warn("APK not found at: {}", apkPath);
            logger.warn("Tests will attempt to use the configured APK path");
        }
    }

    @BeforeMethod(alwaysRun = true)
    public void setUp(Method method) {
        logger.info("----------------------------------------");
        logger.info("Starting test: {}", method.getName());
        logger.info("----------------------------------------");
        
        try {
            // Initialize driver
            driver = DriverManager.initDriver();
            logger.info("Driver initialized successfully for test: {}", method.getName());
        } catch (Exception e) {
            logger.error("Failed to initialize driver: {}", e.getMessage());
            throw new RuntimeException("Driver initialization failed: " + e.getMessage(), e);
        }
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result, Method method) {
        // Capture screenshot on failure
        if (result.getStatus() == ITestResult.FAILURE) {
            logger.error("Test FAILED: {}", method.getName());
            
            if (driver != null) {
                try {
                    // Save screenshot to file
                    String screenshotPath = ScreenshotUtils.captureOnFailure(driver, method.getName());
                    logger.info("Failure screenshot saved: {}", screenshotPath);
                    
                    // Attach to Allure report
                    byte[] screenshot = ScreenshotUtils.captureScreenshotAsBytes(driver);
                    Allure.addAttachment("Failure Screenshot", 
                        new ByteArrayInputStream(screenshot));
                } catch (Exception e) {
                    logger.error("Failed to capture screenshot: {}", e.getMessage());
                }
            }
            
            // Log failure details
            if (result.getThrowable() != null) {
                logger.error("Failure reason: {}", result.getThrowable().getMessage());
            }
        } else if (result.getStatus() == ITestResult.SUCCESS) {
            logger.info("Test PASSED: {}", method.getName());
        } else {
            logger.warn("Test SKIPPED: {}", method.getName());
        }
        
        // Quit driver after each test to ensure clean state
        if (driver != null) {
            try {
                DriverManager.quitDriver();
            } catch (Exception e) {
                logger.warn("Error quitting driver: {}", e.getMessage());
            }
        }
        
        logger.info("----------------------------------------");
    }

    @AfterSuite(alwaysRun = true)
    public void afterSuite() {
        logger.info("========================================");
        logger.info("Cleaning up after test suite...");
        try {
            DriverManager.quitDriver();
        } catch (Exception e) {
            logger.warn("Driver cleanup warning: {}", e.getMessage());
        }
        logger.info("Test Suite Execution Completed");
        logger.info("========================================");
    }

    /**
     * Helper method to attach screenshot to Allure report
     */
    protected void attachScreenshot(String name) {
        if (driver != null) {
            try {
                byte[] screenshot = ScreenshotUtils.captureScreenshotAsBytes(driver);
                Allure.addAttachment(name, new ByteArrayInputStream(screenshot));
                
                // Also save to file
                String screenshotPath = ScreenshotUtils.captureScreenshot(driver, name.replace(" ", "_"));
                logger.info("Screenshot saved: {}", screenshotPath);
            } catch (Exception e) {
                logger.warn("Failed to capture screenshot '{}': {}", name, e.getMessage());
            }
        }
    }

    /**
     * Helper method to add step to Allure report
     */
    protected void logStep(String message) {
        logger.info("STEP: {}", message);
        Allure.step(message);
    }
}

