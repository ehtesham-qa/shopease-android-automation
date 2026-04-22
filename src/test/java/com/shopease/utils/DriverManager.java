package com.shopease.utils;

import com.shopease.config.ConfigManager;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public class DriverManager {

    private static final Logger log = LogManager.getLogger(DriverManager.class);
    private static final ThreadLocal<AndroidDriver> driverThreadLocal = new ThreadLocal<>();

    private DriverManager() {}

    public static AndroidDriver getDriver() {
        return driverThreadLocal.get();
    }

    public static void initDriver() {
        var cfg = ConfigManager.getConfig();
        log.info("Initialising AndroidDriver → device: {}, platform: Android {}",
                cfg.deviceName(), cfg.platformVersion());

        UiAutomator2Options options = new UiAutomator2Options()
                .setDeviceName(cfg.deviceName())
                .setPlatformVersion(cfg.platformVersion())
                .setAutomationName(cfg.automationName())
                .setAppPackage(cfg.appPackage())
                .setAppActivity(cfg.appActivity())
                .setApp(cfg.appPath())
                .setNoReset(false)
                .setFullReset(false)
                .setNewCommandTimeout(Duration.ofSeconds(60))
                .setAndroidInstallTimeout(Duration.ofSeconds(90));

        if (cfg.deviceUdid() != null && !cfg.deviceUdid().isBlank()) {
            options.setUdid(cfg.deviceUdid());
        }

        try {
            AndroidDriver driver = new AndroidDriver(new URL(cfg.appiumServerUrl()), options);
            driver.manage().timeouts()
                    .implicitlyWait(Duration.ofSeconds(cfg.implicitWait()));
            driverThreadLocal.set(driver);
            log.info("AndroidDriver initialised successfully.");
        } catch (MalformedURLException e) {
            throw new RuntimeException("Invalid Appium server URL: " + cfg.appiumServerUrl(), e);
        }
    }

    public static void quitDriver() {
        AndroidDriver driver = driverThreadLocal.get();
        if (driver != null) {
            log.info("Quitting AndroidDriver.");
            driver.quit();
            driverThreadLocal.remove();
        }
    }
}
