package com.automation.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

/**
 * Settings Page Object - Android Settings App
 * Used for demo purposes to showcase locator strategies.
 * 
 * LOCATOR TABLE (Task 2 Requirement):
 * =====================================================================================
 * | Element         | Primary Locator                  | Fallback Locator             |
 * =====================================================================================
 * | Search          | resource-id: search_action_bar   | UiAutomator: text("Search")  |
 * | Network         | UiAutomator: text contains       | XPath: //android.widget...   |
 * | Display         | UiAutomator: text("Display")     | resource-id (if available)   |
 * | Battery         | UiAutomator: textContains        | XPath: battery text          |
 * =====================================================================================
 * 
 * Candidate: [Your Name]
 * Date: November 30, 2025
 */
public class SettingsPage extends BasePage {

    // ==================== LOCATORS ====================
    
    // ELEMENT 1: Search Settings
    // Primary: Resource ID - Most stable, unique identifier
    // Fallback: UiAutomator text selector
    private static final By SEARCH_PRIMARY = AppiumBy.id("com.android.settings:id/search_action_bar");
    private static final By SEARCH_FALLBACK = AppiumBy.androidUIAutomator(
        "new UiSelector().text(\"Search settings\")"
    );
    
    // ELEMENT 2: Network & Internet
    // Primary: UiAutomator with textContains - Handles text variations
    // Fallback: XPath - Last resort, less stable
    private static final By NETWORK_PRIMARY = AppiumBy.androidUIAutomator(
        "new UiSelector().textContains(\"Network\")"
    );
    private static final By NETWORK_FALLBACK = By.xpath(
        "//android.widget.TextView[contains(@text, 'Network')]"
    );
    
    // ELEMENT 3: Display Settings
    // Primary: UiAutomator exact text match
    // Fallback: XPath with exact match
    private static final By DISPLAY_PRIMARY = AppiumBy.androidUIAutomator(
        "new UiSelector().text(\"Display\")"
    );
    private static final By DISPLAY_FALLBACK = By.xpath(
        "//android.widget.TextView[@text='Display']"
    );
    
    // ELEMENT 4: Battery
    // Primary: UiAutomator textContains - Flexible matching
    // Fallback: XPath contains
    private static final By BATTERY_PRIMARY = AppiumBy.androidUIAutomator(
        "new UiSelector().textContains(\"Battery\")"
    );
    private static final By BATTERY_FALLBACK = By.xpath(
        "//android.widget.TextView[contains(@text, 'Battery')]"
    );

    // Additional locators for gestures
    private static final By SETTINGS_TITLE = AppiumBy.androidUIAutomator(
        "new UiSelector().text(\"Settings\")"
    );
    
    private static final By SCROLL_VIEW = AppiumBy.className("android.widget.ScrollView");

    public SettingsPage(AndroidDriver driver) {
        super(driver);
    }

    // ==================== SCREEN 1: MAIN SETTINGS ====================

    /**
     * Verify Settings page is displayed
     */
    public boolean isSettingsPageDisplayed() {
        try {
            return isElementDisplayed(SETTINGS_TITLE) || 
                   isElementDisplayed(SEARCH_PRIMARY) ||
                   isElementDisplayed(SEARCH_FALLBACK);
        } catch (Exception e) {
            logger.warn("Could not verify Settings page: {}", e.getMessage());
            return false;
        }
    }

    /**
     * Click on Search with fallback
     * Demonstrates: Resource ID (primary) + UiAutomator (fallback)
     */
    public void clickSearch() {
        logger.info("Clicking Search settings...");
        WebElement search = findElementWithFallback(SEARCH_PRIMARY, SEARCH_FALLBACK);
        search.click();
    }

    /**
     * Get Search element for assertions
     */
    public WebElement getSearchElement() {
        return findElementWithFallback(SEARCH_PRIMARY, SEARCH_FALLBACK);
    }

    /**
     * Click on Network & Internet with fallback
     * Demonstrates: UiAutomator (primary) + XPath (fallback)
     */
    public void clickNetworkAndInternet() {
        logger.info("Clicking Network & Internet...");
        WebElement network = findElementWithFallback(NETWORK_PRIMARY, NETWORK_FALLBACK);
        network.click();
    }

    /**
     * Get Network element for assertions
     */
    public WebElement getNetworkElement() {
        return findElementWithFallback(NETWORK_PRIMARY, NETWORK_FALLBACK);
    }

    /**
     * Click on Display with fallback
     * Demonstrates: UiAutomator exact text (primary) + XPath (fallback)
     */
    public void clickDisplay() {
        logger.info("Clicking Display...");
        // First scroll to make sure it's visible
        scrollToText("Display");
        WebElement display = findElementWithFallback(DISPLAY_PRIMARY, DISPLAY_FALLBACK);
        display.click();
    }

    /**
     * Get Display element for assertions
     */
    public WebElement getDisplayElement() {
        scrollToText("Display");
        return findElementWithFallback(DISPLAY_PRIMARY, DISPLAY_FALLBACK);
    }

    /**
     * Click on Battery with fallback
     */
    public void clickBattery() {
        logger.info("Clicking Battery...");
        scrollToText("Battery");
        WebElement battery = findElementWithFallback(BATTERY_PRIMARY, BATTERY_FALLBACK);
        battery.click();
    }

    /**
     * Get Battery element for assertions
     */
    public WebElement getBatteryElement() {
        scrollToText("Battery");
        return findElementWithFallback(BATTERY_PRIMARY, BATTERY_FALLBACK);
    }

    /**
     * Scroll down in settings list
     */
    public void scrollDownSettings() {
        gestures.swipeUp(0.5);
    }

    /**
     * Scroll up in settings list
     */
    public void scrollUpSettings() {
        gestures.swipeDown(0.5);
    }

    /**
     * Scroll to specific setting by text
     */
    public boolean scrollToSetting(String settingText) {
        return gestures.scrollToText(settingText);
    }

    /**
     * Long press on an element (for context menu)
     */
    public void longPressOnElement(WebElement element) {
        gestures.longPress(element, 2000);
    }

    /**
     * Tap on element using gesture
     */
    public void tapOnElement(WebElement element) {
        gestures.tap(element);
    }

    /**
     * Get the title text
     */
    public String getPageTitle() {
        try {
            WebElement title = driver.findElement(SETTINGS_TITLE);
            return title.getText();
        } catch (Exception e) {
            return "";
        }
    }
}

