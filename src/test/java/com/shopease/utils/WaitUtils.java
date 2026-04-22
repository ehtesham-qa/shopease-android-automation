package com.shopease.utils;

import com.shopease.config.ConfigManager;
import io.appium.java_client.android.AndroidDriver;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class WaitUtils {

    private static final Logger log = LogManager.getLogger(WaitUtils.class);

    private WaitUtils() {}

    private static WebDriverWait getWait(AndroidDriver driver) {
        return new WebDriverWait(driver, Duration.ofSeconds(ConfigManager.getConfig().explicitWait()));
    }

    private static WebDriverWait getWait(AndroidDriver driver, int seconds) {
        return new WebDriverWait(driver, Duration.ofSeconds(seconds));
    }

    public static WebElement waitForVisible(AndroidDriver driver, By locator) {
        log.debug("Waiting for element to be visible: {}", locator);
        return getWait(driver).until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public static WebElement waitForClickable(AndroidDriver driver, By locator) {
        log.debug("Waiting for element to be clickable: {}", locator);
        return getWait(driver).until(ExpectedConditions.elementToBeClickable(locator));
    }

    public static boolean waitForInvisible(AndroidDriver driver, By locator) {
        log.debug("Waiting for element to be invisible: {}", locator);
        return getWait(driver).until(ExpectedConditions.invisibilityOfElementLocated(locator));
    }

    public static WebElement waitForVisible(AndroidDriver driver, By locator, int seconds) {
        log.debug("Waiting {}s for element to be visible: {}", seconds, locator);
        return getWait(driver, seconds).until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public static boolean isElementPresent(AndroidDriver driver, By locator) {
        try {
            driver.findElement(locator);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}
