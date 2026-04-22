package com.shopease.pages;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;

public class OrderHistoryPage extends BasePage {

    private static final By ORDER_ITEMS      = By.id("com.shopease.app:id/item_order_row");
    private static final By ORDER_ID         = By.id("com.shopease.app:id/tv_order_id");
    private static final By ORDER_STATUS     = By.id("com.shopease.app:id/tv_order_status");
    private static final By ORDER_DATE       = By.id("com.shopease.app:id/tv_order_date");
    private static final By ORDER_TOTAL      = By.id("com.shopease.app:id/tv_order_total");
    private static final By EMPTY_STATE      = By.id("com.shopease.app:id/ll_empty_orders");
    private static final By FILTER_ALL       = By.id("com.shopease.app:id/chip_all");
    private static final By FILTER_ACTIVE    = By.id("com.shopease.app:id/chip_active");
    private static final By FILTER_DELIVERED = By.id("com.shopease.app:id/chip_delivered");
    private static final By FILTER_CANCELLED = By.id("com.shopease.app:id/chip_cancelled");

    public OrderHistoryPage(AndroidDriver driver) {
        super(driver);
    }

    public List<WebElement> getOrders() {
        return driver.findElements(ORDER_ITEMS);
    }

    public int getOrderCount() {
        return getOrders().size();
    }

    public boolean isEmptyStateDisplayed() {
        return isDisplayed(EMPTY_STATE);
    }

    public OrderDetailPage tapOrderAt(int index) {
        getOrders().get(index).click();
        return new OrderDetailPage(driver);
    }

    public OrderHistoryPage tapFilterAll() {
        click(FILTER_ALL);
        return this;
    }

    public OrderHistoryPage tapFilterDelivered() {
        click(FILTER_DELIVERED);
        return this;
    }

    public OrderHistoryPage tapFilterCancelled() {
        click(FILTER_CANCELLED);
        return this;
    }

    public String getFirstOrderStatus() {
        List<WebElement> statuses = driver.findElements(ORDER_STATUS);
        return statuses.isEmpty() ? "" : statuses.get(0).getText();
    }
}
