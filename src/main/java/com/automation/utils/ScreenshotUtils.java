package com.automation.utils;

import io.appium.java_client.android.AndroidDriver;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * Screenshot Utilities
 * 
 * Candidate: [Your Name]
 * Date: November 30, 2025
 */
public class ScreenshotUtils {

    private static final Logger logger = LoggerFactory.getLogger(ScreenshotUtils.class);
    private static final String SCREENSHOT_DIR = "screenshots";

    /**
     * Capture screenshot and save to file
     * 
     * @param driver AndroidDriver instance
     * @param testName Name of the test (used in filename)
     * @return Path to the saved screenshot
     */
    public static String captureScreenshot(AndroidDriver driver, String testName) {
        // Create timestamp
        String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        String fileName = testName + "_" + timestamp + ".png";
        
        // Ensure directory exists
        File dir = new File(SCREENSHOT_DIR);
        if (!dir.exists()) {
            dir.mkdirs();
        }
        
        String filePath = SCREENSHOT_DIR + File.separator + fileName;
        
        try {
            File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            File destination = new File(filePath);
            FileUtils.copyFile(screenshot, destination);
            logger.info("Screenshot saved: {}", filePath);
            return filePath;
        } catch (IOException e) {
            logger.error("Failed to save screenshot: {}", e.getMessage());
            return null;
        }
    }

    /**
     * Capture screenshot as byte array (for Allure reports)
     * 
     * @param driver AndroidDriver instance
     * @return Screenshot as byte array
     */
    public static byte[] captureScreenshotAsBytes(AndroidDriver driver) {
        return ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
    }

    /**
     * Capture screenshot on failure
     * 
     * @param driver AndroidDriver instance
     * @param testName Name of the failed test
     * @return Path to the saved screenshot
     */
    public static String captureOnFailure(AndroidDriver driver, String testName) {
        return captureScreenshot(driver, "FAILED_" + testName);
    }
}

