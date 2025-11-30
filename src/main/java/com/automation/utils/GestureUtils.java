package com.automation.utils;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;
import java.util.Arrays;
import java.util.Collections;

/**
 * Gesture Utilities for Appium
 * Implements tap, long-press, swipe, and scroll actions using W3C Actions
 * 
 * Candidate: [Your Name]
 * Date: November 30, 2025
 */
public class GestureUtils {

    private static final Logger logger = LoggerFactory.getLogger(GestureUtils.class);
    private final AndroidDriver driver;
    private final PointerInput finger;

    public GestureUtils(AndroidDriver driver) {
        this.driver = driver;
        this.finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
    }

    /**
     * Perform a tap action on an element
     * 
     * @param element The element to tap
     */
    public void tap(WebElement element) {
        Point location = element.getLocation();
        Dimension size = element.getSize();
        int centerX = location.getX() + size.getWidth() / 2;
        int centerY = location.getY() + size.getHeight() / 2;
        
        tap(centerX, centerY);
        logger.info("Tapped on element at ({}, {})", centerX, centerY);
    }

    /**
     * Perform a tap action at specific coordinates
     * 
     * @param x X coordinate
     * @param y Y coordinate
     */
    public void tap(int x, int y) {
        Sequence tap = new Sequence(finger, 1);
        tap.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), x, y));
        tap.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        tap.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
        
        driver.perform(Collections.singletonList(tap));
        logger.info("Tapped at coordinates ({}, {})", x, y);
    }

    /**
     * Perform a long-press action on an element
     * 
     * @param element The element to long-press
     * @param durationMs Duration of the long press in milliseconds
     */
    public void longPress(WebElement element, long durationMs) {
        Point location = element.getLocation();
        Dimension size = element.getSize();
        int centerX = location.getX() + size.getWidth() / 2;
        int centerY = location.getY() + size.getHeight() / 2;
        
        longPress(centerX, centerY, durationMs);
        logger.info("Long-pressed on element for {}ms", durationMs);
    }

    /**
     * Perform a long-press action at specific coordinates
     * 
     * @param x X coordinate
     * @param y Y coordinate
     * @param durationMs Duration of the long press in milliseconds
     */
    public void longPress(int x, int y, long durationMs) {
        Sequence longPress = new Sequence(finger, 1);
        longPress.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), x, y));
        longPress.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        longPress.addAction(finger.createPointerMove(Duration.ofMillis(durationMs), PointerInput.Origin.viewport(), x, y));
        longPress.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
        
        driver.perform(Collections.singletonList(longPress));
        logger.info("Long-pressed at ({}, {}) for {}ms", x, y, durationMs);
    }

    /**
     * Perform a swipe action
     * 
     * @param startX Starting X coordinate
     * @param startY Starting Y coordinate
     * @param endX Ending X coordinate
     * @param endY Ending Y coordinate
     * @param durationMs Duration of the swipe in milliseconds
     */
    public void swipe(int startX, int startY, int endX, int endY, long durationMs) {
        Sequence swipe = new Sequence(finger, 1);
        swipe.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), startX, startY));
        swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        swipe.addAction(finger.createPointerMove(Duration.ofMillis(durationMs), PointerInput.Origin.viewport(), endX, endY));
        swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
        
        driver.perform(Collections.singletonList(swipe));
        logger.info("Swiped from ({}, {}) to ({}, {})", startX, startY, endX, endY);
    }

    /**
     * Swipe up on the screen
     * 
     * @param percentage Percentage of the screen to swipe (0.0 to 1.0)
     */
    public void swipeUp(double percentage) {
        Dimension size = driver.manage().window().getSize();
        int startX = size.getWidth() / 2;
        int startY = (int) (size.getHeight() * 0.8);
        int endY = (int) (size.getHeight() * (0.8 - percentage));
        
        swipe(startX, startY, startX, endY, 500);
        logger.info("Swiped up {}% of screen", percentage * 100);
    }

    /**
     * Swipe down on the screen
     * 
     * @param percentage Percentage of the screen to swipe (0.0 to 1.0)
     */
    public void swipeDown(double percentage) {
        Dimension size = driver.manage().window().getSize();
        int startX = size.getWidth() / 2;
        int startY = (int) (size.getHeight() * 0.2);
        int endY = (int) (size.getHeight() * (0.2 + percentage));
        
        swipe(startX, startY, startX, endY, 500);
        logger.info("Swiped down {}% of screen", percentage * 100);
    }

    /**
     * Swipe left on the screen
     * 
     * @param percentage Percentage of the screen to swipe (0.0 to 1.0)
     */
    public void swipeLeft(double percentage) {
        Dimension size = driver.manage().window().getSize();
        int startX = (int) (size.getWidth() * 0.8);
        int endX = (int) (size.getWidth() * (0.8 - percentage));
        int y = size.getHeight() / 2;
        
        swipe(startX, y, endX, y, 500);
        logger.info("Swiped left {}% of screen", percentage * 100);
    }

    /**
     * Swipe right on the screen
     * 
     * @param percentage Percentage of the screen to swipe (0.0 to 1.0)
     */
    public void swipeRight(double percentage) {
        Dimension size = driver.manage().window().getSize();
        int startX = (int) (size.getWidth() * 0.2);
        int endX = (int) (size.getWidth() * (0.2 + percentage));
        int y = size.getHeight() / 2;
        
        swipe(startX, y, endX, y, 500);
        logger.info("Swiped right {}% of screen", percentage * 100);
    }

    /**
     * Scroll to find text using UiScrollable (Android specific)
     * 
     * @param text Text to scroll to
     * @return true if element found, false otherwise
     */
    public boolean scrollToText(String text) {
        try {
            String uiScrollable = String.format(
                "new UiScrollable(new UiSelector().scrollable(true))" +
                ".scrollIntoView(new UiSelector().textContains(\"%s\"))",
                text
            );
            driver.findElement(io.appium.java_client.AppiumBy.androidUIAutomator(uiScrollable));
            logger.info("Scrolled to text: '{}'", text);
            return true;
        } catch (Exception e) {
            logger.warn("Could not scroll to text '{}': {}", text, e.getMessage());
            return false;
        }
    }

    /**
     * Scroll to find element by resource-id using UiScrollable
     * 
     * @param resourceId Resource ID to scroll to
     * @return true if element found, false otherwise
     */
    public boolean scrollToResourceId(String resourceId) {
        try {
            String uiScrollable = String.format(
                "new UiScrollable(new UiSelector().scrollable(true))" +
                ".scrollIntoView(new UiSelector().resourceId(\"%s\"))",
                resourceId
            );
            driver.findElement(io.appium.java_client.AppiumBy.androidUIAutomator(uiScrollable));
            logger.info("Scrolled to resource-id: '{}'", resourceId);
            return true;
        } catch (Exception e) {
            logger.warn("Could not scroll to resource-id '{}': {}", resourceId, e.getMessage());
            return false;
        }
    }

    /**
     * Scroll down until element is found or max scrolls reached
     * 
     * @param element Element locator to find
     * @param maxScrolls Maximum number of scroll attempts
     * @return true if element found, false otherwise
     */
    public boolean scrollDownUntilVisible(WebElement element, int maxScrolls) {
        for (int i = 0; i < maxScrolls; i++) {
            try {
                if (element.isDisplayed()) {
                    logger.info("Element found after {} scrolls", i);
                    return true;
                }
            } catch (Exception e) {
                // Element not found, continue scrolling
            }
            swipeUp(0.5);
        }
        logger.warn("Element not found after {} scrolls", maxScrolls);
        return false;
    }

    /**
     * Double tap on an element
     * 
     * @param element The element to double tap
     */
    public void doubleTap(WebElement element) {
        Point location = element.getLocation();
        Dimension size = element.getSize();
        int centerX = location.getX() + size.getWidth() / 2;
        int centerY = location.getY() + size.getHeight() / 2;
        
        PointerInput finger1 = new PointerInput(PointerInput.Kind.TOUCH, "finger1");
        
        Sequence doubleTap = new Sequence(finger1, 1);
        // First tap
        doubleTap.addAction(finger1.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), centerX, centerY));
        doubleTap.addAction(finger1.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        doubleTap.addAction(finger1.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
        // Short pause
        doubleTap.addAction(finger1.createPointerMove(Duration.ofMillis(100), PointerInput.Origin.viewport(), centerX, centerY));
        // Second tap
        doubleTap.addAction(finger1.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        doubleTap.addAction(finger1.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
        
        driver.perform(Collections.singletonList(doubleTap));
        logger.info("Double-tapped on element at ({}, {})", centerX, centerY);
    }

    /**
     * Pinch zoom in on the screen
     * 
     * @param centerX Center X coordinate for pinch
     * @param centerY Center Y coordinate for pinch
     */
    public void pinchZoomIn(int centerX, int centerY) {
        PointerInput finger1 = new PointerInput(PointerInput.Kind.TOUCH, "finger1");
        PointerInput finger2 = new PointerInput(PointerInput.Kind.TOUCH, "finger2");
        
        int offset = 200;
        
        Sequence seq1 = new Sequence(finger1, 1);
        seq1.addAction(finger1.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), centerX, centerY));
        seq1.addAction(finger1.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        seq1.addAction(finger1.createPointerMove(Duration.ofMillis(500), PointerInput.Origin.viewport(), centerX - offset, centerY - offset));
        seq1.addAction(finger1.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
        
        Sequence seq2 = new Sequence(finger2, 1);
        seq2.addAction(finger2.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), centerX, centerY));
        seq2.addAction(finger2.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        seq2.addAction(finger2.createPointerMove(Duration.ofMillis(500), PointerInput.Origin.viewport(), centerX + offset, centerY + offset));
        seq2.addAction(finger2.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
        
        driver.perform(Arrays.asList(seq1, seq2));
        logger.info("Pinch zoom in performed at ({}, {})", centerX, centerY);
    }
}

