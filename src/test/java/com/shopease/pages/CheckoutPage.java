package com.shopease.pages;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

public class CheckoutPage extends BasePage {

    private static final By ADDRESS_SECTION       = By.id("com.shopease.app:id/ll_address_section");
    private static final By ADD_ADDRESS_BTN       = By.id("com.shopease.app:id/btn_add_address");
    private static final By SELECTED_ADDRESS      = By.id("com.shopease.app:id/tv_selected_address");
    private static final By PAYMENT_SECTION       = By.id("com.shopease.app:id/ll_payment_section");
    private static final By SELECTED_PAYMENT      = By.id("com.shopease.app:id/tv_selected_payment");
    private static final By CHANGE_PAYMENT_BTN    = By.id("com.shopease.app:id/btn_change_payment");
    private static final By ORDER_SUMMARY_SECTION = By.id("com.shopease.app:id/ll_order_summary");
    private static final By SUBTOTAL              = By.id("com.shopease.app:id/tv_checkout_subtotal");
    private static final By DELIVERY_FEE          = By.id("com.shopease.app:id/tv_delivery_fee");
    private static final By DISCOUNT_AMOUNT       = By.id("com.shopease.app:id/tv_checkout_discount");
    private static final By TOTAL_AMOUNT          = By.id("com.shopease.app:id/tv_checkout_total");
    private static final By PLACE_ORDER_BTN       = By.id("com.shopease.app:id/btn_place_order");
    private static final By SAVE_ADDRESS_CHECKBOX = By.id("com.shopease.app:id/cb_save_address");
    private static final By COD_OPTION            = By.id("com.shopease.app:id/rb_cod");
    private static final By CARD_OPTION           = By.id("com.shopease.app:id/rb_card");

    public CheckoutPage(AndroidDriver driver) {
        super(driver);
    }

    public String getSelectedAddress() {
        return getText(SELECTED_ADDRESS);
    }

    public String getSelectedPaymentMethod() {
        return getText(SELECTED_PAYMENT);
    }

    public String getTotalAmount() {
        return getText(TOTAL_AMOUNT);
    }

    public String getDeliveryFee() {
        return getText(DELIVERY_FEE);
    }

    public CheckoutPage selectCashOnDelivery() {
        click(COD_OPTION);
        log.info("Selected Cash on Delivery");
        return this;
    }

    public CheckoutPage selectCardPayment() {
        click(CARD_OPTION);
        log.info("Selected Card payment");
        return this;
    }

    public CheckoutPage tapSaveAddressCheckbox() {
        click(SAVE_ADDRESS_CHECKBOX);
        return this;
    }

    public AddressPage tapAddNewAddress() {
        click(ADD_ADDRESS_BTN);
        return new AddressPage(driver);
    }

    public PaymentPage tapChangePayment() {
        click(CHANGE_PAYMENT_BTN);
        return new PaymentPage(driver);
    }

    public OrderConfirmationPage tapPlaceOrder() {
        click(PLACE_ORDER_BTN);
        log.info("Placed order");
        return new OrderConfirmationPage(driver);
    }

    public boolean isCheckoutPageDisplayed() {
        return isDisplayed(ORDER_SUMMARY_SECTION);
    }
}
