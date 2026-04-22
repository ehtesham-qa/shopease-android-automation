package com.shopease.pages;

import com.shopease.utils.WaitUtils;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

public abstract class BasePage {

    protected final AndroidDriver driver;
    protected final Logger log;

    public BasePage(AndroidDriver driver) {
        this.driver = driver;
        this.log = LogManager.getLogger(this.getClass());
        PageFactory.initElements(new AppiumFieldDecorator(driver, Duration.ofSeconds(10)), this);
    }

    protected void click(By locator) {
        WaitUtils.waitForClickable(driver, locator).click();
        log.debug("Clicked: {}", locator);
    }

    protected void click(WebElement element) {
        WaitUtils.waitForClickable(driver, (By) null);
        element.click();
        log.debug("Clicked element");
    }

    protected void type(By locator, String text) {
        WebElement el = WaitUtils.waitForVisible(driver, locator);
        el.clear();
        el.sendKeys(text);
        log.debug("Typed '{}' into: {}", text, locator);
    }

    protected String getText(By locator) {
        return WaitUtils.waitForVisible(driver, locator).getText();
    }

    protected boolean isDisplayed(By locator) {
        return WaitUtils.isElementPresent(driver, locator);
    }

    protected void scrollDown() {
        JavascriptExecutor js = driver;
        Map<String, Object> params = new HashMap<>();
        params.put("direction", "down");
        params.put("percent", 0.5);
        js.executeScript("mobile: scrollGesture", params);
    }

    protected void scrollToElement(By locator) {
        driver.findElement(
            io.appium.java_client.AppiumBy.androidUIAutomator(
                "new UiScrollable(new UiSelector().scrollable(true))" +
                ".scrollIntoView(new UiSelector().textContains(\"" + locator + "\"))"
            )
        );
    }

    protected void swipeLeft(WebElement element) {
        Map<String, Object> params = new HashMap<>();
        params.put("elementId", ((io.appium.java_client.android.AndroidElement) element).getId());
        params.put("direction", "left");
        params.put("percent", 0.75);
        driver.executeScript("mobile: swipeGesture", params);
    }

    protected void hideKeyboard() {
        try {
            driver.hideKeyboard();
        } catch (Exception ignored) {}
    }

    protected void waitForToast(String toastText, int seconds) {
        new WebDriverWait(driver, Duration.ofSeconds(seconds))
            .until(ExpectedConditions.presenceOfElementLocated(
                io.appium.java_client.AppiumBy.androidUIAutomator(
                    "new UiSelector().text(\"" + toastText + "\")"
                )
            ));
        log.debug("Toast appeared: '{}'", toastText);
    }
}
