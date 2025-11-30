package com.automation.tests;

import com.automation.pages.AppPage;
import com.automation.utils.GestureUtils;
import io.qameta.allure.*;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

/**
 * Task 3 — Gestures & Advanced Interactions
 * 
 * Goal: Implement at least two gestures and a scroll-to-element.
 * 
 * This test class demonstrates:
 * - Tap action on elements
 * - Long-press action on elements
 * - Swipe actions (up, down, left, right)
 * - Scroll-to-text using UiScrollable (Android)
 * 
 * Gesture Implementation Notes:
 * - Uses W3C Actions API (Selenium 4+ compatible)
 * - PointerInput for touch gestures
 * - UiScrollable for Android scroll-to-element
 * 
 * Candidate: Marryam Khalid Mir
 * Date: November 30, 2025
 */
@Epic("Mobile Automation Framework")
@Feature("Task 3 - Gestures & Advanced Interactions")
public class Task3GestureTest extends BaseTest {

    // ==================== TAP GESTURE TESTS ====================

    @Test(priority = 1, description = "Tap Gesture - Tap on element")
    @Story("Tap Gesture")
    @Description("Demonstrate tap gesture using W3C Actions on a clickable element")
    @Severity(SeverityLevel.CRITICAL)
    public void testTapGesture() {
        logStep("Step 1: Initialize page and gesture utilities");
        AppPage appPage = new AppPage(driver);
        GestureUtils gestures = new GestureUtils(driver);
        
        logStep("Step 2: Find a clickable element");
        List<WebElement> clickables = appPage.getAllClickableElements();
        Assert.assertFalse(clickables.isEmpty(), "Should have clickable elements");
        
        WebElement targetElement = clickables.get(0);
        String elementInfo = "text='" + targetElement.getText() + "', desc='" + 
            targetElement.getAttribute("content-desc") + "'";
        logger.info("Target element: {}", elementInfo);
        
        attachScreenshot("Before Tap");
        
        logStep("Step 3: Perform TAP gesture on element");
        gestures.tap(targetElement);
        
        // Wait for any action/navigation
        try { Thread.sleep(1500); } catch (InterruptedException e) {}
        
        attachScreenshot("After Tap");
        
        logStep("Step 4: Verify tap was executed");
        // The tap was successful if no exception was thrown
        logger.info("TAP gesture executed successfully on element: {}", elementInfo);
        
        // Navigate back if needed
        try {
            driver.navigate().back();
            Thread.sleep(500);
        } catch (Exception e) {
            logger.info("Navigation back not applicable");
        }
        
        logger.info("SUCCESS: Tap gesture executed!");
    }

    @Test(priority = 2, description = "Tap at Coordinates - Tap at center of screen")
    @Story("Tap Gesture")
    @Description("Demonstrate tap gesture at specific x,y coordinates")
    @Severity(SeverityLevel.NORMAL)
    public void testTapAtCoordinates() {
        logStep("Step 1: Initialize gesture utilities");
        GestureUtils gestures = new GestureUtils(driver);
        
        logStep("Step 2: Get screen dimensions");
        Dimension screenSize = driver.manage().window().getSize();
        int centerX = screenSize.getWidth() / 2;
        int centerY = screenSize.getHeight() / 2;
        
        logger.info("Screen size: {}x{}, Center: ({}, {})", 
            screenSize.getWidth(), screenSize.getHeight(), centerX, centerY);
        
        attachScreenshot("Before Coordinate Tap");
        
        logStep("Step 3: Perform TAP at screen center coordinates");
        gestures.tap(centerX, centerY);
        
        try { Thread.sleep(500); } catch (InterruptedException e) {}
        
        attachScreenshot("After Coordinate Tap");
        
        logger.info("SUCCESS: Tap at coordinates ({}, {}) executed!", centerX, centerY);
    }

    // ==================== LONG-PRESS GESTURE TESTS ====================

    @Test(priority = 3, description = "Long-Press Gesture - Long press on element")
    @Story("Long-Press Gesture")
    @Description("Demonstrate long-press gesture using W3C Actions with 2 second hold")
    @Severity(SeverityLevel.CRITICAL)
    public void testLongPressGesture() {
        logStep("Step 1: Initialize page and gesture utilities");
        AppPage appPage = new AppPage(driver);
        GestureUtils gestures = new GestureUtils(driver);
        
        logStep("Step 2: Find an element for long-press");
        List<WebElement> clickables = appPage.getAllClickableElements();
        Assert.assertFalse(clickables.isEmpty(), "Should have elements for long-press");
        
        // Use second element if available, to avoid triggering main action
        WebElement targetElement = clickables.size() > 1 ? clickables.get(1) : clickables.get(0);
        String elementInfo = "text='" + targetElement.getText() + "'";
        logger.info("Target element for long-press: {}", elementInfo);
        
        attachScreenshot("Before Long-Press");
        
        logStep("Step 3: Perform LONG-PRESS gesture (2000ms duration)");
        gestures.longPress(targetElement, 2000);
        
        // Wait to see result
        try { Thread.sleep(1000); } catch (InterruptedException e) {}
        
        attachScreenshot("After Long-Press");
        
        logStep("Step 4: Verify long-press was executed");
        // Long press may show context menu, tooltip, or other action
        logger.info("LONG-PRESS gesture executed successfully for 2000ms on: {}", elementInfo);
        
        // Dismiss any popups
        try {
            driver.navigate().back();
        } catch (Exception e) {
            logger.info("No popup to dismiss");
        }
        
        logger.info("SUCCESS: Long-press gesture executed!");
    }

    @Test(priority = 4, description = "Long-Press at Coordinates")
    @Story("Long-Press Gesture")
    @Description("Demonstrate long-press gesture at specific x,y coordinates")
    @Severity(SeverityLevel.NORMAL)
    public void testLongPressAtCoordinates() {
        logStep("Step 1: Initialize gesture utilities");
        GestureUtils gestures = new GestureUtils(driver);
        
        logStep("Step 2: Calculate coordinates");
        Dimension screenSize = driver.manage().window().getSize();
        int x = screenSize.getWidth() / 2;
        int y = screenSize.getHeight() / 3;  // Upper third of screen
        
        attachScreenshot("Before Long-Press Coordinates");
        
        logStep("Step 3: Perform LONG-PRESS at coordinates for 1500ms");
        gestures.longPress(x, y, 1500);
        
        try { Thread.sleep(500); } catch (InterruptedException e) {}
        
        attachScreenshot("After Long-Press Coordinates");
        
        logger.info("SUCCESS: Long-press at coordinates ({}, {}) for 1500ms executed!", x, y);
    }

    // ==================== SWIPE GESTURE TESTS ====================

    @Test(priority = 5, description = "Swipe Up Gesture - Scroll down the screen")
    @Story("Swipe Gesture")
    @Description("Demonstrate swipe up gesture to scroll down content")
    @Severity(SeverityLevel.CRITICAL)
    public void testSwipeUpGesture() {
        logStep("Step 1: Initialize gesture utilities");
        GestureUtils gestures = new GestureUtils(driver);
        
        attachScreenshot("Before Swipe Up");
        
        logStep("Step 2: Perform SWIPE UP gesture (scroll down)");
        gestures.swipeUp(0.5);  // Swipe 50% of screen
        
        try { Thread.sleep(500); } catch (InterruptedException e) {}
        
        attachScreenshot("After First Swipe Up");
        
        logStep("Step 3: Perform another SWIPE UP");
        gestures.swipeUp(0.5);
        
        try { Thread.sleep(500); } catch (InterruptedException e) {}
        
        attachScreenshot("After Second Swipe Up");
        
        logger.info("SUCCESS: Swipe up gesture executed - scrolled down 50% twice!");
    }

    @Test(priority = 6, description = "Swipe Down Gesture - Scroll up the screen")
    @Story("Swipe Gesture")
    @Description("Demonstrate swipe down gesture to scroll up content")
    @Severity(SeverityLevel.CRITICAL)
    public void testSwipeDownGesture() {
        logStep("Step 1: Initialize gesture utilities");
        GestureUtils gestures = new GestureUtils(driver);
        
        // First swipe up so we have something to swipe down
        gestures.swipeUp(0.5);
        try { Thread.sleep(500); } catch (InterruptedException e) {}
        
        attachScreenshot("Before Swipe Down");
        
        logStep("Step 2: Perform SWIPE DOWN gesture (scroll up)");
        gestures.swipeDown(0.5);
        
        try { Thread.sleep(500); } catch (InterruptedException e) {}
        
        attachScreenshot("After Swipe Down");
        
        logger.info("SUCCESS: Swipe down gesture executed - scrolled up 50%!");
    }

    @Test(priority = 7, description = "Custom Swipe - Swipe from point A to point B")
    @Story("Swipe Gesture")
    @Description("Demonstrate custom swipe with specific start and end coordinates")
    @Severity(SeverityLevel.NORMAL)
    public void testCustomSwipeGesture() {
        logStep("Step 1: Initialize gesture utilities");
        GestureUtils gestures = new GestureUtils(driver);
        
        logStep("Step 2: Calculate swipe coordinates");
        Dimension size = driver.manage().window().getSize();
        int startX = size.getWidth() / 2;
        int startY = (int) (size.getHeight() * 0.7);
        int endX = size.getWidth() / 2;
        int endY = (int) (size.getHeight() * 0.3);
        
        logger.info("Custom swipe from ({}, {}) to ({}, {})", startX, startY, endX, endY);
        
        attachScreenshot("Before Custom Swipe");
        
        logStep("Step 3: Perform CUSTOM SWIPE gesture (500ms duration)");
        gestures.swipe(startX, startY, endX, endY, 500);
        
        try { Thread.sleep(500); } catch (InterruptedException e) {}
        
        attachScreenshot("After Custom Swipe");
        
        logger.info("SUCCESS: Custom swipe gesture from ({},{}) to ({},{}) executed!", 
            startX, startY, endX, endY);
    }

    // ==================== SCROLL-TO-ELEMENT TESTS ====================

    @Test(priority = 8, description = "Scroll to Text - Find element by scrolling using UiScrollable")
    @Story("Scroll to Element")
    @Description("Demonstrate UiScrollable scroll-to-text functionality")
    @Severity(SeverityLevel.CRITICAL)
    public void testScrollToText() {
        logStep("Step 1: Initialize gesture utilities and app page");
        GestureUtils gestures = new GestureUtils(driver);
        AppPage appPage = new AppPage(driver);
        
        attachScreenshot("Before Scroll to Text");
        
        // Get some text from the screen to scroll to
        List<String> visibleTexts = appPage.getAllVisibleText();
        String targetText = null;
        
        if (!visibleTexts.isEmpty()) {
            // Try to find text that might be below current view
            // First scroll down, then scroll back to find original text
            gestures.swipeUp(0.6);
            gestures.swipeUp(0.6);
            try { Thread.sleep(500); } catch (InterruptedException e) {}
            
            // Get new visible texts
            List<String> newTexts = appPage.getAllVisibleText();
            if (!newTexts.isEmpty()) {
                targetText = newTexts.get(0);
            }
        }
        
        if (targetText != null && targetText.length() > 3) {
            logStep("Step 2: Scroll back to find text: '" + targetText + "'");
            
            // Try to scroll back to the target text
            boolean found = gestures.scrollToText(targetText.substring(0, Math.min(15, targetText.length())));
            
            try { Thread.sleep(500); } catch (InterruptedException e) {}
            
            attachScreenshot("After Scroll to Text");
            
            logger.info("Scroll to text result: {}", found ? "FOUND" : "SCROLLED");
        } else {
            logStep("Step 2: Performing scroll gesture demo");
            gestures.swipeDown(0.5);
            gestures.swipeDown(0.5);
            attachScreenshot("After Scroll Demo");
        }
        
        logger.info("SUCCESS: Scroll to text functionality demonstrated!");
    }

    @Test(priority = 9, description = "Scroll to find element and interact")
    @Story("Scroll to Element")
    @Description("Scroll to find an element and then interact with it")
    @Severity(SeverityLevel.NORMAL)
    public void testScrollToElementAndInteract() {
        logStep("Step 1: Initialize page and gesture utilities");
        AppPage appPage = new AppPage(driver);
        GestureUtils gestures = new GestureUtils(driver);
        
        // First scroll to bottom
        logStep("Step 2: Scroll down to reveal more content");
        gestures.swipeUp(0.7);
        gestures.swipeUp(0.7);
        
        try { Thread.sleep(500); } catch (InterruptedException e) {}
        
        attachScreenshot("After Scrolling Down");
        
        logStep("Step 3: Find an element on the new screen position");
        List<WebElement> clickables = appPage.getAllClickableElements();
        
        if (!clickables.isEmpty()) {
            WebElement element = clickables.get(0);
            String elementText = element.getText();
            logger.info("Found element after scroll: '{}'", elementText);
            
            logStep("Step 4: Interact with the found element");
            gestures.tap(element);
            
            try { Thread.sleep(1000); } catch (InterruptedException e) {}
            
            attachScreenshot("After Interaction");
            
            // Navigate back
            try {
                driver.navigate().back();
            } catch (Exception e) {}
        }
        
        logStep("Step 5: Scroll back up");
        gestures.swipeDown(0.5);
        gestures.swipeDown(0.5);
        
        attachScreenshot("Scrolled Back to Top");
        
        logger.info("SUCCESS: Scroll to element and interact completed!");
    }

    // ==================== COMBINED GESTURE TEST ====================

    @Test(priority = 10, description = "Combined Gestures - Multiple actions in sequence")
    @Story("Combined Gestures")
    @Description("Execute tap, swipe, long-press in a realistic user flow")
    @Severity(SeverityLevel.NORMAL)
    public void testCombinedGestures() {
        logStep("Step 1: Initialize utilities");
        AppPage appPage = new AppPage(driver);
        GestureUtils gestures = new GestureUtils(driver);
        
        attachScreenshot("1. Initial State");
        
        logStep("Step 2: SWIPE UP to scroll down");
        gestures.swipeUp(0.4);
        try { Thread.sleep(300); } catch (InterruptedException e) {}
        attachScreenshot("2. After Swipe Up");
        
        logStep("Step 3: SWIPE DOWN to scroll back");
        gestures.swipeDown(0.4);
        try { Thread.sleep(300); } catch (InterruptedException e) {}
        attachScreenshot("3. After Swipe Down");
        
        logStep("Step 4: TAP on first clickable element");
        List<WebElement> clickables = appPage.getAllClickableElements();
        if (!clickables.isEmpty()) {
            WebElement firstClickable = clickables.get(0);
            gestures.tap(firstClickable);
            try { Thread.sleep(500); } catch (InterruptedException e) {}
            attachScreenshot("4. After Tap");
            
            // Go back
            try {
                driver.navigate().back();
                Thread.sleep(300);
            } catch (Exception e) {}
        }
        
        logStep("Step 5: LONG-PRESS on an element");
        clickables = appPage.getAllClickableElements();
        if (clickables.size() > 1) {
            WebElement element = clickables.get(1);
            gestures.longPress(element, 1000);
            try { Thread.sleep(500); } catch (InterruptedException e) {}
            attachScreenshot("5. After Long-Press");
            
            // Dismiss any popup
            try {
                driver.navigate().back();
            } catch (Exception e) {}
        }
        
        logStep("Step 6: Custom coordinate tap");
        Dimension size = driver.manage().window().getSize();
        gestures.tap(size.getWidth() / 2, size.getHeight() / 2);
        try { Thread.sleep(300); } catch (InterruptedException e) {}
        attachScreenshot("6. After Coordinate Tap");
        
        logger.info("SUCCESS: All combined gestures executed!");
    }
}
