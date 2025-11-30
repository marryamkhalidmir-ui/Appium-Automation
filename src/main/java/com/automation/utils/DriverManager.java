package com.automation.utils;

import com.automation.config.AppiumConfig;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Driver Manager - Manages Appium driver instances
 * Creates new driver for each test for isolation
 * 
 * Candidate: Marryam Khalid Mir
 * Date: November 30, 2025
 */
public class DriverManager {

    private static final Logger logger = LoggerFactory.getLogger(DriverManager.class);
    private static ThreadLocal<AndroidDriver> driver = new ThreadLocal<>();

    private DriverManager() {
        // Private constructor to prevent instantiation
    }

    /**
     * Initialize the Appium driver
     * Tries APK first, falls back to Settings app if APK fails
     */
    public static AndroidDriver initDriver() {
        // Always create a new driver for test isolation
        quitDriver();
        
        try {
            // Try with APK first
            logger.info("Attempting to use APK from Apk folder...");
            return initDriverInternal(AppiumConfig.getAppCapabilities());
        } catch (Exception e) {
            logger.warn("APK initialization failed: {}. Falling back to Settings app.", e.getMessage());
            return initDriverInternal(AppiumConfig.getDemoCapabilities());
        }
    }
    
    /**
     * Initialize the Appium driver with demo capabilities (Settings app)
     * Use this as fallback if APK testing fails
     */
    public static AndroidDriver initDriverDemo() {
        quitDriver();
        return initDriverInternal(AppiumConfig.getDemoCapabilities());
    }

    /**
     * Initialize the Appium driver with custom capabilities
     * 
     * @param options UiAutomator2Options with desired capabilities
     * @return AndroidDriver instance
     */
    public static AndroidDriver initDriver(UiAutomator2Options options) {
        quitDriver();
        return initDriverInternal(options);
    }
    
    /**
     * Internal method to initialize driver
     */
    private static AndroidDriver initDriverInternal(UiAutomator2Options options) {
        logger.info("========================================");
        logger.info("Initializing Appium Driver...");
        logger.info("Server URL: {}", AppiumConfig.APPIUM_SERVER_URL);
        logger.info("========================================");

        try {
            AndroidDriver androidDriver = new AndroidDriver(
                AppiumConfig.getAppiumServerUrl(),
                options
            );
            
            // Set implicit wait
            androidDriver.manage().timeouts().implicitlyWait(AppiumConfig.IMPLICIT_WAIT);
            
            driver.set(androidDriver);
            
            // Log success with package info
            String packageName = androidDriver.getCurrentPackage();
            String activity = androidDriver.currentActivity();
            logger.info("Driver initialized successfully!");
            logger.info("Connected to app - Package: {}, Activity: {}", packageName, activity);
            
            return androidDriver;
            
        } catch (Exception e) {
            logger.error("Failed to initialize driver: {}", e.getMessage());
            logger.error("Make sure Appium server is running on {}", AppiumConfig.APPIUM_SERVER_URL);
            logger.error("Make sure an Android emulator/device is connected");
            throw new RuntimeException("Failed to initialize Appium driver: " + e.getMessage(), e);
        }
    }

    /**
     * Get the current driver instance
     * 
     * @return AndroidDriver instance or null if not initialized
     */
    public static AndroidDriver getDriver() {
        return driver.get();
    }

    /**
     * Quit the driver and clean up
     */
    public static void quitDriver() {
        if (driver.get() != null) {
            logger.info("Quitting Appium Driver...");
            try {
                driver.get().quit();
                logger.info("Driver quit successfully");
            } catch (Exception e) {
                logger.warn("Error while quitting driver: {}", e.getMessage());
            } finally {
                driver.remove();
            }
        }
    }

    /**
     * Check if driver is initialized
     */
    public static boolean isDriverInitialized() {
        return driver.get() != null;
    }

    /**
     * Reset the app (clear data and restart)
     */
    public static void resetApp() {
        if (driver.get() != null) {
            try {
                logger.info("Resetting app...");
                Object appPackage = driver.get().getCapabilities().getCapability("appPackage");
                if (appPackage != null) {
                    driver.get().terminateApp(appPackage.toString());
                    driver.get().activateApp(appPackage.toString());
                    logger.info("App reset complete");
                }
            } catch (Exception e) {
                logger.warn("Could not reset app: {}", e.getMessage());
            }
        }
    }
}

