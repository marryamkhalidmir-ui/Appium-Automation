package com.automation.tests;

import com.automation.pages.AppPage;
import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

/**
 * Task 1 — Environment & Sanity Check
 * 
 * Goal: Show you can start Appium and run a single test.
 * 
 * What this test does:
 * 1. Starts Appium server (prerequisite - must be running)
 * 2. Launches the APK (app-debug.apk from Apk folder)
 * 3. Verifies the presence of a single element
 * 
 * Candidate: Marryam Khalid Mir
 * Date: November 30, 2025
 */
@Epic("Mobile Automation Framework")
@Feature("Task 1 - Environment & Sanity Check")
public class Task1SanityTest extends BaseTest {

    @Test(priority = 1, description = "Verify app launches successfully and main element is visible")
    @Story("App Launch Verification")
    @Description("Launch the Android app (app-debug.apk) and verify the app loads with visible elements")
    @Severity(SeverityLevel.BLOCKER)
    public void testAppLaunchAndElementPresence() {
        logStep("Step 1: App launched via Appium driver initialization");
        
        // Initialize page object
        AppPage appPage = new AppPage(driver);
        
        logStep("Step 2: Getting current package and activity info");
        String currentPackage = appPage.getCurrentPackage();
        String currentActivity = appPage.getCurrentActivity();
        logger.info("Current Package: {}", currentPackage);
        logger.info("Current Activity: {}", currentActivity);
        
        logStep("Step 3: Verifying app is launched with visible elements");
        
        // Verify the app is launched and has visible elements
        boolean isLaunched = appPage.isAppLaunched();
        
        // Take screenshot as evidence
        attachScreenshot("App Launched");
        
        // Get all visible text for verification
        List<String> visibleTexts = appPage.getAllVisibleText();
        logger.info("Visible texts on screen: {}", visibleTexts);
        
        logStep("Step 4: Asserting app launch success");
        Assert.assertTrue(isLaunched, "App should be launched with visible elements");
        
        logger.info("SUCCESS: App launched! Package: {}, Activity: {}", currentPackage, currentActivity);
    }

    @Test(priority = 2, description = "Verify at least one interactive element is present")
    @Story("Element Presence Verification")
    @Description("Verify that at least one button or clickable element is present on the app screen")
    @Severity(SeverityLevel.CRITICAL)
    public void testInteractiveElementPresence() {
        logStep("Step 1: Navigate to app main screen");
        AppPage appPage = new AppPage(driver);
        
        logStep("Step 2: Looking for interactive elements (buttons, clickables)");
        
        try {
            // Try to find buttons or clickable elements
            var clickableElements = appPage.getAllClickableElements();
            
            attachScreenshot("Interactive Elements Found");
            
            logStep("Step 3: Assert at least one interactive element exists");
            Assert.assertFalse(clickableElements.isEmpty(), 
                "App should have at least one clickable element");
            
            logger.info("SUCCESS: Found {} interactive elements on screen!", clickableElements.size());
            
            // Log details about found elements
            for (int i = 0; i < Math.min(clickableElements.size(), 5); i++) {
                var element = clickableElements.get(i);
                String text = element.getText();
                String contentDesc = element.getAttribute("content-desc");
                logger.info("Element {}: text='{}', content-desc='{}'", i, text, contentDesc);
            }
            
        } catch (Exception e) {
            logger.error("Failed to find interactive elements: {}", e.getMessage());
            attachScreenshot("No Interactive Elements");
            Assert.fail("App should have interactive elements: " + e.getMessage());
        }
    }

    @Test(priority = 3, description = "Verify driver session is active")
    @Story("Driver Session Verification")
    @Description("Confirm that the Appium driver session is properly initialized and active")
    @Severity(SeverityLevel.BLOCKER)
    public void testDriverSessionActive() {
        logStep("Step 1: Check driver is initialized");
        Assert.assertNotNull(driver, "Driver should be initialized");
        
        logStep("Step 2: Check session ID exists");
        String sessionId = driver.getSessionId().toString();
        Assert.assertNotNull(sessionId, "Session ID should not be null");
        Assert.assertFalse(sessionId.isEmpty(), "Session ID should not be empty");
        
        logStep("Step 3: Verify driver can interact with device");
        String packageName = driver.getCurrentPackage();
        Assert.assertNotNull(packageName, "Should be able to get current package");
        
        logger.info("SUCCESS: Driver session active with ID: {}", sessionId);
        logger.info("Current package: {}", packageName);
        
        attachScreenshot("Active Session");
    }

    @Test(priority = 4, description = "Verify app package and activity info")
    @Story("App Info Verification")
    @Description("Log and verify the APK package name and main activity")
    @Severity(SeverityLevel.NORMAL)
    public void testAppPackageAndActivity() {
        logStep("Step 1: Get app package name");
        String packageName = driver.getCurrentPackage();
        Assert.assertNotNull(packageName, "Package name should not be null");
        logger.info("App Package: {}", packageName);
        
        logStep("Step 2: Get current activity");
        String activity = driver.currentActivity();
        Assert.assertNotNull(activity, "Activity should not be null");
        logger.info("Current Activity: {}", activity);
        
        logStep("Step 3: Get device capabilities");
        var capabilities = driver.getCapabilities();
        logger.info("Platform: {}", capabilities.getCapability("platformName"));
        logger.info("Device: {}", capabilities.getCapability("deviceName"));
        logger.info("Automation: {}", capabilities.getCapability("automationName"));
        
        attachScreenshot("App Info Captured");
        
        logger.info("SUCCESS: App info captured successfully!");
    }
}
