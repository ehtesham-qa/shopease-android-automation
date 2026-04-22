package com.shopease.pages;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

public class OrderDetailPage extends BasePage {

    private static final By ORDER_ID        = By.id("com.shopease.app:id/tv_detail_order_id");
    private static final By ORDER_STATUS    = By.id("com.shopease.app:id/tv_detail_status");
    private static final By TRACKING_NUMBER = By.id("com.shopease.app:id/tv_tracking_number");
    private static final By DELIVERY_DATE   = By.id("com.shopease.app:id/tv_delivery_date");
    private static final By TOTAL_AMOUNT    = By.id("com.shopease.app:id/tv_detail_total");
    private static final By CANCEL_BTN      = By.id("com.shopease.app:id/btn_cancel_order");
    private static final By REORDER_BTN     = By.id("com.shopease.app:id/btn_reorder");

    public OrderDetailPage(AndroidDriver driver) {
        super(driver);
    }

    public String getOrderId()        { return getText(ORDER_ID);        }
    public String getOrderStatus()    { return getText(ORDER_STATUS);    }
    public String getTrackingNumber() { return getText(TRACKING_NUMBER); }
    public String getDeliveryDate()   { return getText(DELIVERY_DATE);   }
    public String getTotalAmount()    { return getText(TOTAL_AMOUNT);    }

    public boolean isCancelButtonDisplayed() {
        return isDisplayed(CANCEL_BTN);
    }

    public OrderHistoryPage tapCancelOrder() {
        click(CANCEL_BTN);
        log.info("Tapped cancel order");
        return new OrderHistoryPage(driver);
    }

    public CartPage tapReorder() {
        click(REORDER_BTN);
        return new CartPage(driver);
    }
}
