package com.automation.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

/**
 * Network Settings Page Object - Screen 2
 * Demonstrates additional locator strategies on a different screen.
 * 
 * LOCATOR TABLE (Task 2 - Screen 2):
 * =====================================================================================
 * | Element         | Primary Locator                  | Fallback Locator             |
 * =====================================================================================
 * | WiFi Toggle     | resource-id: wifi_switch         | UiAutomator: className       |
 * | WiFi Text       | UiAutomator: text("Wi-Fi")       | XPath: wifi text             |
 * | Airplane Mode   | UiAutomator: textContains        | resource-id                  |
 * | Mobile Network  | UiAutomator: textContains        | XPath                        |
 * =====================================================================================
 * 
 * Candidate: [Your Name]
 * Date: November 30, 2025
 */
public class NetworkSettingsPage extends BasePage {

    // ==================== LOCATORS ====================

    // ELEMENT 1: WiFi Toggle/Section
    // Primary: UiAutomator with text
    // Fallback: XPath
    private static final By WIFI_PRIMARY = AppiumBy.androidUIAutomator(
        "new UiSelector().textContains(\"Wi-Fi\")"
    );
    private static final By WIFI_FALLBACK = By.xpath(
        "//android.widget.TextView[contains(@text, 'Wi-Fi')]"
    );

    // ELEMENT 2: Airplane Mode
    // Primary: UiAutomator textContains
    // Fallback: XPath
    private static final By AIRPLANE_PRIMARY = AppiumBy.androidUIAutomator(
        "new UiSelector().textContains(\"Airplane\")"
    );
    private static final By AIRPLANE_FALLBACK = By.xpath(
        "//android.widget.TextView[contains(@text, 'Airplane')]"
    );

    // Page Title
    private static final By PAGE_TITLE = AppiumBy.androidUIAutomator(
        "new UiSelector().textContains(\"Network\")"
    );

    // Back button
    private static final By BACK_BUTTON = AppiumBy.accessibilityId("Navigate up");

    public NetworkSettingsPage(AndroidDriver driver) {
        super(driver);
    }

    /**
     * Check if Network Settings page is displayed
     */
    public boolean isNetworkSettingsDisplayed() {
        try {
            return isElementDisplayed(PAGE_TITLE);
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Click on WiFi
     */
    public void clickWiFi() {
        logger.info("Clicking WiFi...");
        WebElement wifi = findElementWithFallback(WIFI_PRIMARY, WIFI_FALLBACK);
        wifi.click();
    }

    /**
     * Get WiFi element
     */
    public WebElement getWiFiElement() {
        return findElementWithFallback(WIFI_PRIMARY, WIFI_FALLBACK);
    }

    /**
     * Click on Airplane Mode
     */
    public void clickAirplaneMode() {
        logger.info("Clicking Airplane Mode...");
        WebElement airplane = findElementWithFallback(AIRPLANE_PRIMARY, AIRPLANE_FALLBACK);
        airplane.click();
    }

    /**
     * Get Airplane Mode element
     */
    public WebElement getAirplaneModeElement() {
        return findElementWithFallback(AIRPLANE_PRIMARY, AIRPLANE_FALLBACK);
    }

    /**
     * Navigate back to main settings
     */
    public void navigateBack() {
        try {
            driver.findElement(BACK_BUTTON).click();
        } catch (Exception e) {
            driver.navigate().back();
        }
    }

    /**
     * Get page title text
     */
    public String getPageTitle() {
        return getText(PAGE_TITLE);
    }

    /**
     * Long press on WiFi for additional options
     */
    public void longPressWiFi() {
        WebElement wifi = getWiFiElement();
        gestures.longPress(wifi, 2000);
    }
}

