@echo off
echo ========================================
echo Appium Mobile Automation - Server Start
echo Candidate: Marryam Khalid Mir
echo Date: November 30, 2025
echo ========================================
echo.

REM Check if Node.js/npm is available
where npm >nul 2>nul
if %ERRORLEVEL% NEQ 0 (
    echo [ERROR] Node.js/npm is not installed
    echo Please install from: https://nodejs.org/
    pause
    exit /b 1
)

REM Check if Appium is installed
where appium >nul 2>nul
if %ERRORLEVEL% NEQ 0 (
    echo [INFO] Appium not found. Installing...
    call npm install -g appium
    call appium driver install uiautomator2
)

REM Check for UiAutomator2 driver
echo [INFO] Checking installed drivers...
call appium driver list --installed 2>nul

REM Check if ADB is available
echo.
echo [INFO] Checking for connected devices...
where adb >nul 2>nul
if %ERRORLEVEL% EQU 0 (
    adb devices
) else (
    echo [WARNING] ADB not found. Make sure ANDROID_HOME is set.
)

echo.
echo [INFO] Starting Appium Server on port 4723...
echo [INFO] Server URL: http://127.0.0.1:4723
echo [INFO] Press Ctrl+C to stop the server
echo.
echo ========================================
appium --port 4723 --allow-insecure chromedriver_autodownload --relaxed-security
