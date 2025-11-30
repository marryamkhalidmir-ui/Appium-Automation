@echo off
echo ========================================
echo APK Information Extractor
echo ========================================
echo.

set APK_PATH=Apk\app-debug.apk

if not exist "%APK_PATH%" (
    echo [ERROR] APK not found: %APK_PATH%
    pause
    exit /b 1
)

echo [INFO] APK Path: %APK_PATH%
echo.

REM Try to use aapt from Android SDK
set AAPT_PATH=%ANDROID_HOME%\build-tools

REM Find the latest build-tools version
for /f "delims=" %%i in ('dir /b /ad /o-n "%AAPT_PATH%" 2^>nul') do (
    set LATEST_BUILD_TOOLS=%%i
    goto :found
)

:found
if defined LATEST_BUILD_TOOLS (
    set AAPT_EXE=%AAPT_PATH%\%LATEST_BUILD_TOOLS%\aapt.exe
    
    if exist "%AAPT_EXE%" (
        echo [INFO] Using aapt from: %AAPT_EXE%
        echo.
        echo ========================================
        echo Package Information:
        echo ========================================
        "%AAPT_EXE%" dump badging "%APK_PATH%" 2>nul | findstr /i "package: launchable-activity"
        echo.
        echo ========================================
        echo Application Label:
        echo ========================================
        "%AAPT_EXE%" dump badging "%APK_PATH%" 2>nul | findstr /i "application-label"
        echo.
    ) else (
        echo [WARNING] aapt not found at: %AAPT_EXE%
        echo [INFO] Install Android SDK Build Tools
    )
) else (
    echo [WARNING] Build tools not found in ANDROID_HOME
    echo [INFO] Set ANDROID_HOME environment variable
)

echo.
echo ========================================
echo Alternative: Use ADB to get package info
echo ========================================
echo.
echo After installing the APK, run:
echo   adb shell pm list packages
echo   adb shell dumpsys package ^<package_name^>
echo.

pause

