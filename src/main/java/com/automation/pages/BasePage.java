package com.automation.pages;

import com.automation.config.AppiumConfig;
import com.automation.utils.GestureUtils;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

/**
 * Base Page Object - Contains common methods for all pages
 * 
 * Candidate: [Your Name]
 * Date: November 30, 2025
 */
public abstract class BasePage {

    protected final Logger logger = LoggerFactory.getLogger(this.getClass());
    protected final AndroidDriver driver;
    protected final WebDriverWait wait;
    protected final GestureUtils gestures;

    public BasePage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, AppiumConfig.EXPLICIT_WAIT);
        this.gestures = new GestureUtils(driver);
    }

    // ==================== WAIT METHODS ====================

    /**
     * Wait for element to be visible
     */
    protected WebElement waitForVisible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    /**
     * Wait for element to be clickable
     */
    protected WebElement waitForClickable(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    /**
     * Wait for element to be present
     */
    protected WebElement waitForPresence(By locator) {
        return wait.until(ExpectedConditions.presenceOfElementLocated(locator));
    }

    // ==================== ELEMENT METHODS ====================

    /**
     * Find element with primary locator, fallback to secondary if primary fails
     * 
     * @param primary Primary locator strategy
     * @param fallback Fallback locator strategy
     * @return WebElement found
     */
    protected WebElement findElementWithFallback(By primary, By fallback) {
        try {
            return driver.findElement(primary);
        } catch (NoSuchElementException e) {
            logger.warn("Primary locator failed, trying fallback: {}", fallback);
            return driver.findElement(fallback);
        }
    }

    /**
     * Check if element is displayed
     */
    protected boolean isElementDisplayed(By locator) {
        try {
            return driver.findElement(locator).isDisplayed();
        } catch (NoSuchElementException e) {
            return false;
        }
    }

    /**
     * Get element text
     */
    protected String getText(By locator) {
        return waitForVisible(locator).getText();
    }

    /**
     * Click on element
     */
    protected void click(By locator) {
        waitForClickable(locator).click();
    }

    /**
     * Send keys to element
     */
    protected void sendKeys(By locator, String text) {
        WebElement element = waitForVisible(locator);
        element.clear();
        element.sendKeys(text);
    }

    /**
     * Get attribute value
     */
    protected String getAttribute(By locator, String attribute) {
        return waitForPresence(locator).getAttribute(attribute);
    }

    // ==================== LOCATOR STRATEGIES ====================

    /**
     * Find element by Accessibility ID (preferred)
     */
    protected WebElement findByAccessibilityId(String accessibilityId) {
        return driver.findElement(AppiumBy.accessibilityId(accessibilityId));
    }

    /**
     * Find element by Resource ID
     */
    protected WebElement findByResourceId(String resourceId) {
        return driver.findElement(AppiumBy.id(resourceId));
    }

    /**
     * Find element by UiAutomator (Android specific)
     */
    protected WebElement findByUiAutomator(String uiAutomatorSelector) {
        return driver.findElement(AppiumBy.androidUIAutomator(uiAutomatorSelector));
    }

    /**
     * Find element by XPath (use as last resort)
     */
    protected WebElement findByXPath(String xpath) {
        return driver.findElement(By.xpath(xpath));
    }

    /**
     * Find elements by class name
     */
    protected List<WebElement> findAllByClassName(String className) {
        return driver.findElements(AppiumBy.className(className));
    }

    // ==================== GESTURE METHODS ====================

    /**
     * Tap on element
     */
    protected void tapElement(WebElement element) {
        gestures.tap(element);
    }

    /**
     * Long press on element
     */
    protected void longPressElement(WebElement element, long durationMs) {
        gestures.longPress(element, durationMs);
    }

    /**
     * Swipe up
     */
    protected void swipeUp() {
        gestures.swipeUp(0.5);
    }

    /**
     * Swipe down
     */
    protected void swipeDown() {
        gestures.swipeDown(0.5);
    }

    /**
     * Scroll to text
     */
    protected boolean scrollToText(String text) {
        return gestures.scrollToText(text);
    }
}

