# Appium Mobile Automation Framework

**Candidate:** Marryam Khalid Mir  
**Date:** November 30, 2025  
**Language:** Java  
**Framework:** TestNG + Allure  

---

## 📋 Table of Contents

1. [Project Overview](#project-overview)
2. [Prerequisites](#prerequisites)
3. [Installation & Setup](#installation--setup)
4. [Project Structure](#project-structure)
5. [Capabilities Configuration](#capabilities-configuration)
6. [Running Tests](#running-tests)
7. [Task 1: Environment & Sanity Check](#task-1-environment--sanity-check)
8. [Task 2: Locator Selection & Robustness](#task-2-locator-selection--robustness)
9. [Task 3: Gestures & Advanced Interactions](#task-3-gestures--advanced-interactions)
10. [Test Reports](#test-reports)
11. [Known Limitations](#known-limitations)

---

## 📱 Project Overview

This is an Appium-based mobile automation framework built with Java, demonstrating:
- Environment setup and sanity testing
- Multiple locator strategies with fallback patterns
- Gesture implementations (tap, long-press, swipe, scroll)
- Page Object Model design pattern
- Allure reporting integration

**Target App:** `app-debug.apk` (Kotlin App in `Apk/` folder)

---

## 🔧 Prerequisites

### Required Software

| Software | Version | Download |
|----------|---------|----------|
| Java JDK | 11+ | [Oracle JDK](https://www.oracle.com/java/technologies/downloads/) |
| Maven | 3.8+ | [Apache Maven](https://maven.apache.org/download.cgi) |
| Node.js | 18+ | [Node.js](https://nodejs.org/) |
| Appium | 2.0+ | `npm install -g appium` |
| Android Studio | Latest | [Android Studio](https://developer.android.com/studio) |
| Allure | 2.24+ | [Allure CLI](https://docs.qameta.io/allure/) |

### Android Setup

1. Install Android Studio and create an emulator (API 30+)
2. Set `ANDROID_HOME` environment variable
3. Add platform-tools to PATH:
   ```
   ANDROID_HOME=C:\Users\<user>\AppData\Local\Android\Sdk
   PATH=%ANDROID_HOME%\platform-tools;%ANDROID_HOME%\tools
   ```

### Appium Setup

```bash
# Install Appium globally
npm install -g appium

# Install UiAutomator2 driver
appium driver install uiautomator2

# Verify installation
appium --version
appium driver list --installed
```

---

## 🚀 Installation & Setup

### Step 1: Navigate to Project

```bash
cd D:\appium-mobile-automation
```

### Step 2: Install Maven Dependencies

```bash
mvn clean install -DskipTests
```

### Step 3: Start Android Emulator

```bash
# List available emulators
emulator -list-avds

# Start emulator
emulator -avd <avd_name>

# Or via Android Studio: Tools > Device Manager > Start
```

### Step 4: Start Appium Server

```bash
# Option 1: Use the batch script
start_appium.bat

# Option 2: Manual start
appium --port 4723 --allow-insecure chromedriver_autodownload --relaxed-security
```

### Step 5: Verify Device Connection

```bash
adb devices
# Expected output:
# emulator-5554   device
```

### Step 6: Run Tests

```bash
# Option 1: Use the batch script
run_tests.bat

# Option 2: Maven command
mvn clean test
```

---

## 📁 Project Structure

```
appium-mobile-automation/
├── Apk/
│   └── app-debug.apk              # Target APK for testing
├── pom.xml                        # Maven dependencies
├── testng.xml                     # TestNG suite configuration
├── README.md                      # This file
├── start_appium.bat               # Appium server startup script
├── run_tests.bat                  # Test execution script
├── get_apk_info.bat               # APK info extraction utility
│
├── src/
│   ├── main/java/com/automation/
│   │   ├── config/
│   │   │   └── AppiumConfig.java  # Capabilities & server config
│   │   ├── pages/
│   │   │   ├── BasePage.java      # Base page with common methods
│   │   │   ├── AppPage.java       # Generic app page object
│   │   │   ├── SettingsPage.java  # Android Settings page (fallback)
│   │   │   └── NetworkSettingsPage.java
│   │   └── utils/
│   │       ├── DriverManager.java   # Driver factory
│   │       ├── GestureUtils.java    # Gesture implementations
│   │       └── ScreenshotUtils.java # Screenshot capture
│   │
│   └── test/java/com/automation/tests/
│       ├── BaseTest.java            # Test base class
│       ├── Task1SanityTest.java     # Task 1: Environment tests
│       ├── Task2LocatorTest.java    # Task 2: Locator tests
│       └── Task3GestureTest.java    # Task 3: Gesture tests
│
├── screenshots/                    # Captured screenshots
└── reports/                        # Test reports
```

---

## ⚙️ Capabilities Configuration

### Sample Appium Capabilities (from `AppiumConfig.java`)

```java
// APK Testing Capabilities
UiAutomator2Options options = new UiAutomator2Options();
options.setPlatformName("Android");
options.setDeviceName("emulator-5554");
options.setAutomationName("UiAutomator2");
options.setApp("/path/to/Apk/app-debug.apk");
options.setCapability("appium:autoGrantPermissions", true);
options.setCapability("appium:ignoreHiddenApiPolicyError", true);
options.setCapability("appium:disableWindowAnimation", true);
options.setNoReset(false);
options.setNewCommandTimeout(Duration.ofSeconds(300));
```

### Appium Server Settings

| Property | Value |
|----------|-------|
| Server URL | `http://127.0.0.1:4723` |
| Implicit Wait | 15 seconds |
| Explicit Wait | 20 seconds |
| Command Timeout | 300 seconds |

---

## 🏃 Running Tests

### Run All Tests

```bash
mvn clean test
```

### Run Specific Task

```bash
# Task 1 - Sanity Tests
mvn test -Dtest=Task1SanityTest

# Task 2 - Locator Tests
mvn test -Dtest=Task2LocatorTest

# Task 3 - Gesture Tests
mvn test -Dtest=Task3GestureTest
```

### Generate Allure Report

```bash
# Run tests and generate report
mvn clean test allure:report

# Open report in browser
mvn allure:serve
```

---

## ✅ Task 1: Environment & Sanity Check

### Goal
Show you can start Appium and run a single test.

### Test Class
`Task1SanityTest.java`

### Tests Included

| Test | Description |
|------|-------------|
| `testAppLaunchAndElementPresence` | Launch APK and verify app loads with visible elements |
| `testInteractiveElementPresence` | Verify at least one button/clickable element exists |
| `testDriverSessionActive` | Confirm driver session is properly initialized |
| `testAppPackageAndActivity` | Log and verify APK package name and activity |

### Sample Capabilities Snippet

```java
UiAutomator2Options options = new UiAutomator2Options();
options.setPlatformName("Android");
options.setDeviceName("emulator-5554");
options.setAutomationName("UiAutomator2");
options.setApp("D:/appium-mobile-automation/Apk/app-debug.apk");
options.setCapability("autoGrantPermissions", true);
```

---

## 🎯 Task 2: Locator Selection & Robustness

### Goal
Demonstrate understanding of locator strategies with robust fallback locators.

### Test Class
`Task2LocatorTest.java`

### Locator Table

| Element | Primary Locator | Fallback Locator | Rationale |
|---------|-----------------|------------------|-----------|
| **Button** | `Accessibility ID (content-desc)` | `UiAutomator: className("android.widget.Button")` | Accessibility IDs are stable, test-friendly identifiers. Class-based fallback ensures element is found. |
| **Text Element** | `UiAutomator: textContains()` | `XPath: //TextView[contains(@text,'...')]` | UiAutomator is fast and reliable. XPath provides universal fallback for complex queries. |
| **Input Field** | `Resource ID (android:id)` | `UiAutomator: className("EditText")` | Resource IDs are unique developer-set identifiers. Class fallback finds any input. |
| **Clickable** | `Content Description` | `UiAutomator: clickable(true)` | Content-desc designed for testing. Clickable selector as universal fallback. |

### Implementation Pattern (findWithFallback)

```java
private WebElement findWithFallback(By primary, By fallback, String elementName) {
    try {
        WebElement element = driver.findElement(primary);
        logger.info("Found '{}' using PRIMARY locator", elementName);
        return element;
    } catch (NoSuchElementException e) {
        logger.warn("Primary failed, trying FALLBACK for '{}'", elementName);
        return driver.findElement(fallback);
    }
}
```

### Tests Included

| Test | Locator Strategy |
|------|------------------|
| `testButtonElementWithAccessibilityId` | Accessibility ID + UiAutomator className |
| `testTextElementWithUiAutomator` | UiAutomator text + XPath |
| `testInputFieldWithResourceId` | Resource ID + UiAutomator className |
| `testClickableWithContentDescription` | Content-desc + UiAutomator clickable |
| `testAllLocatorsInSequence` | All strategies verified |

---

## 👆 Task 3: Gestures & Advanced Interactions

### Goal
Implement tap, long-press, swipe, and scroll-to-element.

### Test Class
`Task3GestureTest.java`

### Gesture Implementations

#### 1. TAP Gesture (W3C Actions API)

```java
public void tap(WebElement element) {
    Point location = element.getLocation();
    Dimension size = element.getSize();
    int centerX = location.getX() + size.getWidth() / 2;
    int centerY = location.getY() + size.getHeight() / 2;
    
    Sequence tap = new Sequence(finger, 1);
    tap.addAction(finger.createPointerMove(Duration.ZERO, 
        PointerInput.Origin.viewport(), centerX, centerY));
    tap.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
    tap.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
    
    driver.perform(Collections.singletonList(tap));
}
```

#### 2. LONG-PRESS Gesture

```java
public void longPress(WebElement element, long durationMs) {
    Sequence longPress = new Sequence(finger, 1);
    longPress.addAction(finger.createPointerMove(Duration.ZERO, 
        PointerInput.Origin.viewport(), centerX, centerY));
    longPress.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
    longPress.addAction(finger.createPointerMove(Duration.ofMillis(durationMs), 
        PointerInput.Origin.viewport(), centerX, centerY));
    longPress.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
    
    driver.perform(Collections.singletonList(longPress));
}
```

#### 3. SWIPE Gesture

```java
public void swipe(int startX, int startY, int endX, int endY, long durationMs) {
    Sequence swipe = new Sequence(finger, 1);
    swipe.addAction(finger.createPointerMove(Duration.ZERO, 
        PointerInput.Origin.viewport(), startX, startY));
    swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
    swipe.addAction(finger.createPointerMove(Duration.ofMillis(durationMs), 
        PointerInput.Origin.viewport(), endX, endY));
    swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
    
    driver.perform(Collections.singletonList(swipe));
}
```

#### 4. SCROLL-TO-TEXT (UiScrollable)

```java
public boolean scrollToText(String text) {
    String uiScrollable = String.format(
        "new UiScrollable(new UiSelector().scrollable(true))" +
        ".scrollIntoView(new UiSelector().textContains(\"%s\"))",
        text
    );
    driver.findElement(AppiumBy.androidUIAutomator(uiScrollable));
    return true;
}
```

### Tests Included

| Test | Gesture Type |
|------|--------------|
| `testTapGesture` | Tap on element |
| `testTapAtCoordinates` | Tap at x,y coordinates |
| `testLongPressGesture` | Long-press (2000ms) |
| `testLongPressAtCoordinates` | Long-press at x,y |
| `testSwipeUpGesture` | Swipe up (scroll down) |
| `testSwipeDownGesture` | Swipe down (scroll up) |
| `testCustomSwipeGesture` | Custom swipe path |
| `testScrollToText` | UiScrollable scroll-to-text |
| `testScrollToElementAndInteract` | Scroll + interact |
| `testCombinedGestures` | All gestures in sequence |

---

## 📊 Test Reports

### Allure Report Generation

```bash
# Generate and serve report (opens in browser)
mvn allure:serve

# Generate report only
mvn allure:report
# Report location: target/site/allure-maven-plugin/
```

### TestNG Report

After running tests, find reports at:
- `target/surefire-reports/index.html`
- `target/surefire-reports/emailable-report.html`

### Screenshots

Automatically captured:
- On test success: `screenshots/<testName>_<timestamp>.png`
- On test failure: `screenshots/FAILED_<testName>_<timestamp>.png`
- All screenshots are also attached to Allure reports

---

## ⚠️ Known Limitations & Flakiness

### Known Limitations

1. **APK Dependency**: Tests require the `app-debug.apk` in the Apk folder
2. **Android Only**: iOS support requires additional configuration and XCUITest driver
3. **Emulator/Device Required**: Tests require a running Android emulator or connected device
4. **Appium Server**: Appium server must be running before test execution
5. **Dynamic UI**: Tests are designed to work with various app layouts but may need adjustment for specific apps

### Potential Flakiness & Mitigations

| Issue | Mitigation |
|-------|------------|
| Element load timing | Explicit waits (20s) and implicit waits (15s) implemented |
| Scroll position variance | UiScrollable with scrollIntoView for reliable scrolling |
| UI text variations | TextContains locators handle text variations |
| Emulator startup delay | BeforeMethod waits for driver initialization |
| Animation interference | `disableWindowAnimation` capability set |
| Permission dialogs | `autoGrantPermissions` capability set |

### Troubleshooting

```bash
# Check Appium server status
curl http://127.0.0.1:4723/status

# Check Appium logs (start with logging)
appium --log appium.log

# Verify device connection
adb devices

# Check app installation
adb shell pm list packages | findstr <package_name>

# Clear app data
adb shell pm clear <package_name>

# Restart ADB server
adb kill-server
adb start-server
```

---

## 📝 Sample Test Execution Log

```
[TestNG] Running: testng.xml

========================================
Starting Test Suite Execution
Candidate: Automation Candidate
Date: November 30, 2025
========================================

----------------------------------------
Starting test: testAppLaunchAndElementPresence
----------------------------------------
[INFO] Initializing Appium Driver...
[INFO] Server URL: http://127.0.0.1:4723
[INFO] Driver initialized successfully!
[INFO] Connected to app - Package: com.example.app, Activity: .MainActivity
[INFO] STEP: Step 1: App launched via Appium driver initialization
[INFO] STEP: Step 2: Getting current package and activity info
[INFO] Current Package: com.example.app
[INFO] Current Activity: .MainActivity
[INFO] STEP: Step 3: Verifying app is launched with visible elements
[INFO] Screenshot saved: screenshots/App_Launched_20251130_120000.png
[INFO] Test PASSED: testAppLaunchAndElementPresence
----------------------------------------

===============================================
Appium Mobile Automation Suite
Total tests run: 19, Passes: 19, Failures: 0, Skips: 0
===============================================
```

---

## 📞 Contact

**Candidate:** Marryam Khalid Mir  
**Date:** November 30, 2025  

---

*This framework was developed as part of a mobile automation assessment.*
