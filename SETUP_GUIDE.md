# Complete Setup Guide for Appium Mobile Automation

**Candidate:** Marryam Khalid Mir  
**Date:** November 30, 2025

This guide will help you set up the complete environment for running the Appium mobile automation tests.

---

## 📋 Prerequisites Checklist

| Component | Required Version | Status |
|-----------|------------------|--------|
| Java JDK | 11 or higher | ⬜ Install |
| Maven | 3.8+ | ⬜ Install |
| Node.js | 18+ (LTS) | ⬜ Install |
| Appium | 2.0+ | ⬜ Install |
| Android Studio | Latest | ⬜ Install |
| Android Emulator | API 30+ | ⬜ Create |

---

## 🔧 Step-by-Step Installation

### Step 1: Install Java JDK 11+

1. Download from [Oracle JDK](https://www.oracle.com/java/technologies/downloads/#java11) or [OpenJDK](https://adoptium.net/)
2. Install JDK
3. Set Environment Variables:
   ```
   JAVA_HOME = C:\Program Files\Java\jdk-11
   PATH = %JAVA_HOME%\bin;%PATH%
   ```
4. Verify:
   ```bash
   java -version
   # Should show: java version "11.x.x"
   ```

### Step 2: Install Maven

1. Download from [Apache Maven](https://maven.apache.org/download.cgi)
2. Extract to `C:\Program Files\Apache\maven`
3. Set Environment Variables:
   ```
   MAVEN_HOME = C:\Program Files\Apache\maven
   PATH = %MAVEN_HOME%\bin;%PATH%
   ```
4. Verify:
   ```bash
   mvn --version
   ```

### Step 3: Install Node.js

1. Download from [Node.js](https://nodejs.org/) (LTS version)
2. Run installer (includes npm)
3. Verify:
   ```bash
   node --version
   npm --version
   ```

### Step 4: Install Android Studio & SDK

1. Download from [Android Studio](https://developer.android.com/studio)
2. Run installer
3. During setup, install:
   - Android SDK
   - Android SDK Platform-Tools
   - Android SDK Build-Tools
   - Android Emulator
4. Create an emulator:
   - Open Android Studio → Tools → Device Manager
   - Click "Create Device"
   - Select Pixel 4 or similar
   - Select API 30 or higher
   - Complete setup

5. Set Environment Variables:
   ```
   ANDROID_HOME = C:\Users\<username>\AppData\Local\Android\Sdk
   PATH = %ANDROID_HOME%\platform-tools;%ANDROID_HOME%\emulator;%PATH%
   ```

6. Verify:
   ```bash
   adb devices
   emulator -list-avds
   ```

### Step 5: Install Appium

1. Open Command Prompt as Administrator
2. Install Appium:
   ```bash
   npm install -g appium
   ```
3. Install UiAutomator2 driver:
   ```bash
   appium driver install uiautomator2
   ```
4. Verify:
   ```bash
   appium --version
   appium driver list --installed
   ```

### Step 6: (Optional) Install Allure for Reports

1. Download from [Allure Releases](https://github.com/allure-framework/allure2/releases)
2. Extract to `C:\Program Files\allure`
3. Add to PATH:
   ```
   PATH = C:\Program Files\allure\bin;%PATH%
   ```
4. Verify:
   ```bash
   allure --version
   ```

---

## 🚀 Running the Tests

### 1. Start Android Emulator

```bash
# List available emulators
emulator -list-avds

# Start emulator (replace with your AVD name)
emulator -avd Pixel_4_API_30

# Wait for device to be ready
adb wait-for-device
```

### 2. Start Appium Server

Open a new terminal:
```bash
cd D:\appium-mobile-automation
start_appium.bat

# Or manually:
appium --port 4723 --allow-insecure chromedriver_autodownload --relaxed-security
```

### 3. Run Tests

Open another terminal:
```bash
cd D:\appium-mobile-automation

# Build project
mvn clean install -DskipTests

# Run all tests
mvn clean test

# Or run specific task:
mvn test -Dtest=Task1SanityTest
mvn test -Dtest=Task2LocatorTest
mvn test -Dtest=Task3GestureTest
```

### 4. View Reports

```bash
# Open Allure report
mvn allure:serve

# Or view TestNG report at:
# target\surefire-reports\index.html
```

---

## 🔍 Troubleshooting

### Java Version Too Old
```
Error: Unsupported class file major version
```
Solution: Install Java 11+ and ensure JAVA_HOME points to it.

### Appium Server Not Running
```
Error: Connection refused to http://127.0.0.1:4723
```
Solution: Start Appium server using `start_appium.bat`

### No Devices Connected
```
Error: Could not find a connected device
```
Solution: Start Android emulator or connect a real device.

### ADB Not Found
```
Error: 'adb' is not recognized
```
Solution: Set ANDROID_HOME and add platform-tools to PATH.

### Maven Not Found
```
Error: 'mvn' is not recognized
```
Solution: Install Maven and add to PATH.

---

## 📱 Quick Environment Setup Script (Windows)

Create a file `setup_env.bat`:

```batch
@echo off
echo Setting up environment variables...

REM Adjust these paths according to your installation
set JAVA_HOME=C:\Program Files\Java\jdk-11
set MAVEN_HOME=C:\Program Files\Apache\maven
set ANDROID_HOME=%USERPROFILE%\AppData\Local\Android\Sdk
set PATH=%JAVA_HOME%\bin;%MAVEN_HOME%\bin;%ANDROID_HOME%\platform-tools;%ANDROID_HOME%\emulator;%PATH%

echo Environment configured!
echo Java: %JAVA_HOME%
echo Maven: %MAVEN_HOME%  
echo Android: %ANDROID_HOME%

cmd /k
```

Run this before executing tests.

---

## ✅ Verification Checklist

Run these commands to verify your setup:

```bash
# Java (should be 11+)
java -version

# Maven
mvn --version

# Node.js
node --version
npm --version

# Appium
appium --version
appium driver list --installed

# Android
adb devices
emulator -list-avds
```

All commands should succeed without errors.

---

## 📞 Support

If you encounter issues:
1. Check the troubleshooting section above
2. Review Appium logs: `appium --log appium.log`
3. Check ADB status: `adb devices`
4. Restart all services and try again
