package com.automation.config;

import io.appium.java_client.android.options.UiAutomator2Options;
import java.io.File;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

/**
 * Appium Configuration Class
 * Contains desired capabilities and server configuration.
 * 
 * Candidate: Marryam Khalid Mir
 * Date: November 30, 2025
 */
public class AppiumConfig {

    // Appium Server Configuration
    public static final String APPIUM_SERVER_URL = "http://127.0.0.1:4723";
    
    // Timeouts
    public static final Duration IMPLICIT_WAIT = Duration.ofSeconds(15);
    public static final Duration EXPLICIT_WAIT = Duration.ofSeconds(20);
    public static final int NEW_COMMAND_TIMEOUT = 300;
    
    // APK Configuration - Update these based on your APK
    public static final String APK_PATH = getProjectPath() + "/Apk/app-debug.apk";
    
    // These will be auto-detected by Appium when using setApp()
    // If you need specific values, uncomment and set them:
    // public static final String APP_PACKAGE = "com.example.app";
    // public static final String APP_ACTIVITY = ".MainActivity";

    /**
     * Get project root path
     */
    private static String getProjectPath() {
        return System.getProperty("user.dir");
    }

    /**
     * Get Appium Server URL
     */
    public static URL getAppiumServerUrl() {
        try {
            return new URL(APPIUM_SERVER_URL);
        } catch (MalformedURLException e) {
            throw new RuntimeException("Invalid Appium Server URL: " + APPIUM_SERVER_URL, e);
        }
    }

    /**
     * Get Android capabilities for the Kotlin APK
     * Primary configuration for testing the provided app-debug.apk
     */
    public static UiAutomator2Options getAppCapabilities() {
        UiAutomator2Options options = new UiAutomator2Options();
        
        // Get absolute path to APK
        File apkFile = new File(APK_PATH);
        String absoluteApkPath = apkFile.getAbsolutePath();
        
        options.setPlatformName("Android");
        options.setDeviceName("emulator-5554");  // Will auto-detect if only one device
        options.setAutomationName("UiAutomator2");
        options.setApp(absoluteApkPath);
        
        // Auto-detect package and activity from APK
        options.setCapability("appium:autoGrantPermissions", true);
        options.setCapability("appium:ignoreHiddenApiPolicyError", true);
        options.setCapability("appium:disableWindowAnimation", true);
        
        options.setNoReset(false);  // Install fresh for each session
        options.setFullReset(false); // Don't uninstall after test
        options.setNewCommandTimeout(Duration.ofSeconds(NEW_COMMAND_TIMEOUT));
        
        return options;
    }

    /**
     * Get Android capabilities for demo (using Android Settings app)
     * Fallback configuration if APK testing fails
     */
    public static UiAutomator2Options getDemoCapabilities() {
        UiAutomator2Options options = new UiAutomator2Options();
        
        options.setPlatformName("Android");
        options.setDeviceName("emulator-5554");
        options.setAutomationName("UiAutomator2");
        options.setAppPackage("com.android.settings");
        options.setAppActivity(".Settings");
        options.setNoReset(true);
        options.setNewCommandTimeout(Duration.ofSeconds(NEW_COMMAND_TIMEOUT));
        options.setCapability("autoGrantPermissions", true);
        
        return options;
    }

    /**
     * Get Android capabilities with custom APK path
     * 
     * @param apkPath Path to the APK file
     */
    public static UiAutomator2Options getAppCapabilities(String apkPath) {
        UiAutomator2Options options = new UiAutomator2Options();
        
        File apkFile = new File(apkPath);
        String absoluteApkPath = apkFile.getAbsolutePath();
        
        options.setPlatformName("Android");
        options.setDeviceName("emulator-5554");
        options.setAutomationName("UiAutomator2");
        options.setApp(absoluteApkPath);
        options.setNoReset(false);
        options.setFullReset(false);
        options.setNewCommandTimeout(Duration.ofSeconds(NEW_COMMAND_TIMEOUT));
        options.setCapability("autoGrantPermissions", true);
        options.setCapability("ignoreHiddenApiPolicyError", true);
        
        return options;
    }

    /**
     * Get capabilities for Chrome browser testing
     */
    public static UiAutomator2Options getChromeCapabilities() {
        UiAutomator2Options options = new UiAutomator2Options();
        
        options.setPlatformName("Android");
        options.setDeviceName("emulator-5554");
        options.setAutomationName("UiAutomator2");
        options.setCapability("browserName", "Chrome");
        options.setNoReset(true);
        options.setNewCommandTimeout(Duration.ofSeconds(NEW_COMMAND_TIMEOUT));
        
        return options;
    }
}

