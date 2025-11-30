@echo off
echo ========================================
echo Appium Mobile Automation Test Runner
echo Candidate: Marryam Khalid Mir
echo Date: November 30, 2025
echo ========================================
echo.

REM Set environment variables
set JAVA_HOME=C:\Program Files\Java\jdk-25
set PATH=%JAVA_HOME%\bin;C:\apache-maven-3.9.6\bin;C:\Program Files\nodejs;%APPDATA%\npm;%USERPROFILE%\AppData\Local\Android\Sdk\platform-tools;%PATH%
set ANDROID_HOME=%USERPROFILE%\AppData\Local\Android\Sdk

echo [INFO] Environment configured:
echo   JAVA_HOME: %JAVA_HOME%
echo   ANDROID_HOME: %ANDROID_HOME%
echo.

echo [INFO] Java Version:
java -version
echo.

echo [INFO] Checking connected devices...
adb devices
echo.

echo [INFO] Checking Appium server status...
curl -s http://127.0.0.1:4723/status >nul 2>nul
if %ERRORLEVEL% NEQ 0 (
    echo [WARNING] Appium server is not running!
    echo [INFO] Starting Appium server in background...
    start "Appium Server" /min appium --port 4723 --allow-insecure chromedriver_autodownload --relaxed-security
    echo [INFO] Waiting 10 seconds for server to start...
    timeout /t 10 /nobreak >nul
) else (
    echo [INFO] Appium server is running
)
echo.

echo ========================================
echo Running Maven Tests
echo ========================================
echo.

cd /d D:\appium-mobile-automation
mvn clean test -e

echo.
echo ========================================
echo Generating Reports
echo ========================================

REM Generate Allure report
mvn allure:report 2>nul

echo.
echo ========================================
echo Test Execution Complete!
echo ========================================
echo.
echo Reports available at:
echo   - TestNG: target\surefire-reports\index.html
echo   - Allure: target\site\allure-maven-plugin\index.html
echo   - Screenshots: screenshots\
echo.

pause

