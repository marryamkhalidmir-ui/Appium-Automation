package com.automation.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * App Page Object - Generic page for the Kotlin APK
 * Provides flexible element location strategies that can adapt to the app's UI.
 * 
 * LOCATOR TABLE (Task 2 Requirement):
 * =====================================================================================
 * | Element          | Primary Locator                  | Fallback Locator            |
 * =====================================================================================
 * | Main Button/CTA  | Accessibility ID                 | UiAutomator className       |
 * | Text Input       | resource-id                      | UiAutomator className       |
 * | List Items       | UiAutomator text/description     | XPath                       |
 * | Navigation       | content-desc                     | resource-id                 |
 * =====================================================================================
 * 
 * Candidate: Marryam Khalid Mir
 * Date: November 30, 2025
 */
public class AppPage extends BasePage {

    // ==================== GENERIC LOCATORS ====================
    
    // Buttons
    private static final By BUTTON_BY_CLASS = AppiumBy.className("android.widget.Button");
    private static final By IMAGE_BUTTON_BY_CLASS = AppiumBy.className("android.widget.ImageButton");
    
    // Text elements
    private static final By TEXT_VIEW_BY_CLASS = AppiumBy.className("android.widget.TextView");
    private static final By EDIT_TEXT_BY_CLASS = AppiumBy.className("android.widget.EditText");
    
    // Lists and containers
    private static final By RECYCLER_VIEW = AppiumBy.className("androidx.recyclerview.widget.RecyclerView");
    private static final By LIST_VIEW = AppiumBy.className("android.widget.ListView");
    private static final By SCROLL_VIEW = AppiumBy.className("android.widget.ScrollView");
    
    // Image views
    private static final By IMAGE_VIEW = AppiumBy.className("android.widget.ImageView");
    
    // Clickable elements
    private static final By CLICKABLE_ELEMENTS = AppiumBy.androidUIAutomator(
        "new UiSelector().clickable(true)"
    );

    public AppPage(AndroidDriver driver) {
        super(driver);
    }

    // ==================== PAGE VERIFICATION ====================

    /**
     * Verify app is launched by checking for any visible elements
     */
    public boolean isAppLaunched() {
        try {
            // Wait for any visible element
            Thread.sleep(3000); // Allow app to fully load
            
            // Try multiple element types
            List<WebElement> elements = driver.findElements(TEXT_VIEW_BY_CLASS);
            if (!elements.isEmpty()) {
                logger.info("App launched: found {} TextView elements", elements.size());
                return true;
            }
            
            // Try View elements
            elements = driver.findElements(AppiumBy.className("android.view.View"));
            if (!elements.isEmpty()) {
                logger.info("App launched: found {} View elements", elements.size());
                return true;
            }
            
            // Try any clickable elements
            elements = driver.findElements(CLICKABLE_ELEMENTS);
            if (!elements.isEmpty()) {
                logger.info("App launched: found {} clickable elements", elements.size());
                return true;
            }
            
            logger.warn("No elements found on screen");
            return false;
        } catch (Exception e) {
            logger.warn("Could not verify app launch: {}", e.getMessage());
            return false;
        }
    }

    /**
     * Get all visible text on screen
     */
    public List<String> getAllVisibleText() {
        List<String> allTexts = new ArrayList<>();
        
        // Get text from TextViews
        List<WebElement> textViews = driver.findElements(TEXT_VIEW_BY_CLASS);
        for (WebElement tv : textViews) {
            try {
                String text = tv.getText();
                if (text != null && !text.isEmpty()) {
                    allTexts.add(text);
                }
            } catch (Exception e) {
                // Skip problematic elements
            }
        }
        
        // Also get text from Buttons
        List<WebElement> buttons = driver.findElements(BUTTON_BY_CLASS);
        for (WebElement btn : buttons) {
            try {
                String text = btn.getText();
                if (text != null && !text.isEmpty()) {
                    allTexts.add(text);
                }
            } catch (Exception e) {
                // Skip problematic elements
            }
        }
        
        logger.info("Found {} text elements total", allTexts.size());
        return allTexts;
    }

    /**
     * Get current activity name
     */
    public String getCurrentActivity() {
        return driver.currentActivity();
    }

    /**
     * Get current package name
     */
    public String getCurrentPackage() {
        return driver.getCurrentPackage();
    }

    // ==================== ELEMENT 1: BUTTONS (Accessibility ID + UiAutomator) ====================

    /**
     * Find button by accessibility ID (Primary)
     * Rationale: Accessibility IDs are stable, test-friendly identifiers
     */
    public WebElement findButtonByAccessibilityId(String accessibilityId) {
        By primary = AppiumBy.accessibilityId(accessibilityId);
        By fallback = AppiumBy.androidUIAutomator(
            String.format("new UiSelector().className(\"android.widget.Button\").description(\"%s\")", accessibilityId)
        );
        return findElementWithFallback(primary, fallback);
    }

    /**
     * Find button by text
     */
    public WebElement findButtonByText(String text) {
        By primary = AppiumBy.androidUIAutomator(
            String.format("new UiSelector().className(\"android.widget.Button\").text(\"%s\")", text)
        );
        By fallback = By.xpath(
            String.format("//android.widget.Button[@text='%s']", text)
        );
        return findElementWithFallback(primary, fallback);
    }

    /**
     * Get first visible button
     */
    public WebElement getFirstButton() {
        List<WebElement> buttons = driver.findElements(BUTTON_BY_CLASS);
        if (!buttons.isEmpty()) {
            return buttons.get(0);
        }
        // Fallback to image buttons
        List<WebElement> imageButtons = driver.findElements(IMAGE_BUTTON_BY_CLASS);
        if (!imageButtons.isEmpty()) {
            return imageButtons.get(0);
        }
        throw new RuntimeException("No buttons found on screen");
    }

    /**
     * Get all buttons on screen
     */
    public List<WebElement> getAllButtons() {
        return driver.findElements(BUTTON_BY_CLASS);
    }

    // ==================== ELEMENT 2: TEXT INPUT (Resource ID + UiAutomator) ====================

    /**
     * Find input field by resource ID (Primary)
     * Rationale: Resource IDs are unique and stable identifiers
     */
    public WebElement findInputByResourceId(String resourceId) {
        By primary = AppiumBy.id(resourceId);
        By fallback = AppiumBy.androidUIAutomator(
            "new UiSelector().className(\"android.widget.EditText\")"
        );
        return findElementWithFallback(primary, fallback);
    }

    /**
     * Find input field by hint text
     */
    public WebElement findInputByHint(String hintText) {
        By primary = AppiumBy.androidUIAutomator(
            String.format("new UiSelector().className(\"android.widget.EditText\").textContains(\"%s\")", hintText)
        );
        By fallback = By.xpath(
            String.format("//android.widget.EditText[contains(@text,'%s')]", hintText)
        );
        return findElementWithFallback(primary, fallback);
    }

    /**
     * Get first input field
     */
    public WebElement getFirstInputField() {
        return driver.findElement(EDIT_TEXT_BY_CLASS);
    }

    /**
     * Get all input fields
     */
    public List<WebElement> getAllInputFields() {
        return driver.findElements(EDIT_TEXT_BY_CLASS);
    }

    /**
     * Type text into input field
     */
    public void typeIntoInput(WebElement input, String text) {
        input.clear();
        input.sendKeys(text);
        logger.info("Typed '{}' into input field", text);
    }

    // ==================== ELEMENT 3: TEXT ELEMENTS (UiAutomator + XPath) ====================

    /**
     * Find text element by exact text (Primary)
     * Rationale: Exact text match for consistent labels
     */
    public WebElement findTextByExactMatch(String text) {
        By primary = AppiumBy.androidUIAutomator(
            String.format("new UiSelector().text(\"%s\")", text)
        );
        By fallback = By.xpath(
            String.format("//android.widget.TextView[@text='%s']", text)
        );
        return findElementWithFallback(primary, fallback);
    }

    /**
     * Find text element by partial text (Primary)
     * Rationale: TextContains handles text variations
     */
    public WebElement findTextByPartialMatch(String partialText) {
        By primary = AppiumBy.androidUIAutomator(
            String.format("new UiSelector().textContains(\"%s\")", partialText)
        );
        By fallback = By.xpath(
            String.format("//android.widget.TextView[contains(@text,'%s')]", partialText)
        );
        return findElementWithFallback(primary, fallback);
    }

    /**
     * Assert text is present on screen
     */
    public boolean isTextPresent(String text) {
        try {
            findTextByPartialMatch(text);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    // ==================== ELEMENT 4: CLICKABLE ELEMENTS (Content-desc + Resource ID) ====================

    /**
     * Find clickable element by content description (Primary)
     * Rationale: Content description is used for accessibility and is stable
     */
    public WebElement findByContentDescription(String contentDesc) {
        By primary = AppiumBy.accessibilityId(contentDesc);
        By fallback = AppiumBy.androidUIAutomator(
            String.format("new UiSelector().description(\"%s\")", contentDesc)
        );
        return findElementWithFallback(primary, fallback);
    }

    /**
     * Get all clickable elements
     */
    public List<WebElement> getAllClickableElements() {
        return driver.findElements(CLICKABLE_ELEMENTS);
    }

    /**
     * Click on any clickable element by index
     */
    public void clickElementByIndex(int index) {
        List<WebElement> clickables = getAllClickableElements();
        if (index < clickables.size()) {
            clickables.get(index).click();
            logger.info("Clicked element at index {}", index);
        } else {
            throw new RuntimeException("Index " + index + " out of bounds. Found " + clickables.size() + " elements");
        }
    }

    // ==================== GESTURE METHODS ====================

    /**
     * Tap on element using gesture
     */
    public void tapOnElement(WebElement element) {
        gestures.tap(element);
    }

    /**
     * Long press on element
     */
    public void longPressOnElement(WebElement element, long durationMs) {
        gestures.longPress(element, durationMs);
    }

    /**
     * Scroll down the page
     */
    public void scrollDown() {
        gestures.swipeUp(0.5);
    }

    /**
     * Scroll up the page
     */
    public void scrollUp() {
        gestures.swipeDown(0.5);
    }

    /**
     * Scroll to find text
     */
    public boolean scrollToFindText(String text) {
        return gestures.scrollToText(text);
    }

    // ==================== DEBUG METHODS ====================

    /**
     * Print all visible elements (for debugging)
     */
    public void debugPrintAllElements() {
        logger.info("=== DEBUG: All Visible Elements ===");
        
        List<WebElement> textViews = driver.findElements(TEXT_VIEW_BY_CLASS);
        logger.info("TextViews ({}):", textViews.size());
        for (WebElement tv : textViews) {
            String text = tv.getText();
            if (text != null && !text.isEmpty()) {
                logger.info("  - '{}'", text);
            }
        }
        
        List<WebElement> buttons = driver.findElements(BUTTON_BY_CLASS);
        logger.info("Buttons ({}):", buttons.size());
        for (WebElement btn : buttons) {
            logger.info("  - '{}' | '{}'", btn.getText(), btn.getAttribute("content-desc"));
        }
        
        List<WebElement> inputs = driver.findElements(EDIT_TEXT_BY_CLASS);
        logger.info("Input Fields ({}):", inputs.size());
        
        logger.info("=== END DEBUG ===");
    }

    /**
     * Get page source for debugging
     */
    public String getPageSource() {
        return driver.getPageSource();
    }
}

