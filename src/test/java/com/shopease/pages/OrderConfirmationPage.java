package com.shopease.pages;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

public class OrderConfirmationPage extends BasePage {

    private static final By SUCCESS_ICON     = By.id("com.shopease.app:id/iv_order_success");
    private static final By ORDER_ID_TEXT    = By.id("com.shopease.app:id/tv_order_id");
    private static final By TOTAL_TEXT       = By.id("com.shopease.app:id/tv_confirm_total");
    private static final By DELIVERY_ETA     = By.id("com.shopease.app:id/tv_delivery_eta");
    private static final By TRACK_ORDER_BTN  = By.id("com.shopease.app:id/btn_track_order");
    private static final By CONTINUE_BTN     = By.id("com.shopease.app:id/btn_continue_shopping");

    public OrderConfirmationPage(AndroidDriver driver) {
        super(driver);
    }

    public boolean isOrderSuccessDisplayed() {
        return isDisplayed(SUCCESS_ICON);
    }

    public String getOrderId() {
        return getText(ORDER_ID_TEXT);
    }

    public String getOrderTotal() {
        return getText(TOTAL_TEXT);
    }

    public String getDeliveryEta() {
        return getText(DELIVERY_ETA);
    }

    public OrderHistoryPage tapTrackOrder() {
        click(TRACK_ORDER_BTN);
        return new OrderHistoryPage(driver);
    }

    public HomePage tapContinueShopping() {
        click(CONTINUE_BTN);
        return new HomePage(driver);
    }
}
