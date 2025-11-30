@echo off
echo ========================================
echo Appium Mobile Automation Test Runner
echo Candidate: Marryam Khalid Mir
echo Date: November 30, 2025
echo ========================================
echo.

REM Check if Maven is available
where mvn >nul 2>nul
if %ERRORLEVEL% NEQ 0 (
    echo [ERROR] Maven is not installed or not in PATH
    echo Please install Maven from: https://maven.apache.org/download.cgi
    echo.
    pause
    exit /b 1
)

REM Check if ADB is available (Android device check)
echo [INFO] Checking for connected Android devices...
where adb >nul 2>nul
if %ERRORLEVEL% EQU 0 (
    adb devices
    echo.
) else (
    echo [WARNING] ADB not found. Make sure ANDROID_HOME is set and platform-tools is in PATH
    echo.
)

REM Verify APK exists
if exist "Apk\app-debug.apk" (
    echo [INFO] APK found: Apk\app-debug.apk
) else (
    echo [WARNING] APK not found at Apk\app-debug.apk
)
echo.

REM Check if Appium server is running
echo [INFO] Checking Appium server connection...
curl -s http://127.0.0.1:4723/status >nul 2>nul
if %ERRORLEVEL% NEQ 0 (
    echo [WARNING] Appium server may not be running on port 4723
    echo [WARNING] Please run start_appium.bat in a separate terminal first
    echo.
    set /p continue="Continue anyway? (y/n): "
    if /i not "%continue%"=="y" (
        exit /b 1
    )
) else (
    echo [INFO] Appium server is running
)
echo.

echo [INFO] Starting test execution...
echo.

REM Run Maven tests with detailed output
call mvn clean test -e

echo.
echo ========================================
echo Test execution completed!
echo ========================================
echo.
echo Reports available at:
echo   - TestNG: target\surefire-reports\index.html
echo   - Allure: Run 'mvn allure:serve' to view
echo   - Screenshots: screenshots\
echo.

REM Generate Allure report
echo [INFO] Generating Allure report...
call mvn allure:report 2>nul

echo.
pause
