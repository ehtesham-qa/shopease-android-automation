package com.shopease.pages;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;

public class CartPage extends BasePage {

    private static final By CART_ITEMS        = By.id("com.shopease.app:id/item_cart_row");
    private static final By ITEM_NAME         = By.id("com.shopease.app:id/tv_cart_item_name");
    private static final By ITEM_PRICE        = By.id("com.shopease.app:id/tv_cart_item_price");
    private static final By ITEM_QTY          = By.id("com.shopease.app:id/tv_cart_item_qty");
    private static final By REMOVE_ITEM_BTN   = By.id("com.shopease.app:id/iv_remove_item");
    private static final By PROMO_CODE_FIELD  = By.id("com.shopease.app:id/et_promo_code");
    private static final By APPLY_PROMO_BTN   = By.id("com.shopease.app:id/btn_apply_promo");
    private static final By PROMO_SUCCESS_MSG = By.id("com.shopease.app:id/tv_promo_success");
    private static final By PROMO_ERROR_MSG   = By.id("com.shopease.app:id/tv_promo_error");
    private static final By SUBTOTAL          = By.id("com.shopease.app:id/tv_subtotal");
    private static final By DISCOUNT_ROW      = By.id("com.shopease.app:id/tv_discount");
    private static final By TOTAL_AMOUNT      = By.id("com.shopease.app:id/tv_total");
    private static final By PROCEED_BTN       = By.id("com.shopease.app:id/btn_proceed_checkout");
    private static final By EMPTY_CART        = By.id("com.shopease.app:id/ll_empty_cart");
    private static final By CONTINUE_SHOPPING = By.id("com.shopease.app:id/btn_continue_shopping");

    public CartPage(AndroidDriver driver) {
        super(driver);
    }

    public List<WebElement> getCartItems() {
        return driver.findElements(CART_ITEMS);
    }

    public int getItemCount() {
        return getCartItems().size();
    }

    public boolean isCartEmpty() {
        return isDisplayed(EMPTY_CART);
    }

    public String getSubtotal() {
        return getText(SUBTOTAL);
    }

    public String getTotalAmount() {
        return getText(TOTAL_AMOUNT);
    }

    public CartPage enterPromoCode(String code) {
        type(PROMO_CODE_FIELD, code);
        return this;
    }

    public CartPage applyPromoCode() {
        click(APPLY_PROMO_BTN);
        log.info("Applied promo code");
        return this;
    }

    public CartPage enterAndApplyPromo(String code) {
        return enterPromoCode(code).applyPromoCode();
    }

    public String getPromoSuccessMessage() {
        return getText(PROMO_SUCCESS_MSG);
    }

    public String getPromoErrorMessage() {
        return getText(PROMO_ERROR_MSG);
    }

    public boolean isPromoSuccessDisplayed() {
        return isDisplayed(PROMO_SUCCESS_MSG);
    }

    public boolean isPromoErrorDisplayed() {
        return isDisplayed(PROMO_ERROR_MSG);
    }

    public boolean isDiscountRowDisplayed() {
        return isDisplayed(DISCOUNT_ROW);
    }

    public CheckoutPage tapProceedToCheckout() {
        click(PROCEED_BTN);
        log.info("Proceeding to checkout");
        return new CheckoutPage(driver);
    }

    public HomePage tapContinueShopping() {
        click(CONTINUE_SHOPPING);
        return new HomePage(driver);
    }
}
