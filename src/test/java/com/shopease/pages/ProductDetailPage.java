package com.shopease.pages;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

public class ProductDetailPage extends BasePage {

    private static final By PRODUCT_NAME      = By.id("com.shopease.app:id/tv_product_name");
    private static final By PRODUCT_PRICE     = By.id("com.shopease.app:id/tv_product_price");
    private static final By PRODUCT_RATING    = By.id("com.shopease.app:id/tv_rating");
    private static final By PRODUCT_SKU       = By.id("com.shopease.app:id/tv_sku");
    private static final By ADD_TO_CART_BTN   = By.id("com.shopease.app:id/btn_add_to_cart");
    private static final By BUY_NOW_BTN       = By.id("com.shopease.app:id/btn_buy_now");
    private static final By WISHLIST_BTN      = By.id("com.shopease.app:id/iv_wishlist");
    private static final By QTY_INCREMENT     = By.id("com.shopease.app:id/btn_qty_plus");
    private static final By QTY_DECREMENT     = By.id("com.shopease.app:id/btn_qty_minus");
    private static final By QTY_VALUE         = By.id("com.shopease.app:id/tv_quantity");
    private static final By OUT_OF_STOCK_LABEL = By.id("com.shopease.app:id/tv_out_of_stock");
    private static final By SIZE_SELECTOR     = By.id("com.shopease.app:id/rv_sizes");
    private static final By COLOR_SELECTOR    = By.id("com.shopease.app:id/rv_colors");
    private static final By CART_TOAST        = By.id("com.shopease.app:id/toast_added_to_cart");

    public ProductDetailPage(AndroidDriver driver) {
        super(driver);
    }

    public String getProductName() {
        return getText(PRODUCT_NAME);
    }

    public String getProductPrice() {
        return getText(PRODUCT_PRICE);
    }

    public String getRating() {
        return getText(PRODUCT_RATING);
    }

    public boolean isOutOfStock() {
        return isDisplayed(OUT_OF_STOCK_LABEL);
    }

    public CartPage tapAddToCart() {
        click(ADD_TO_CART_BTN);
        log.info("Tapped Add to Cart");
        return new CartPage(driver);
    }

    public CheckoutPage tapBuyNow() {
        click(BUY_NOW_BTN);
        log.info("Tapped Buy Now");
        return new CheckoutPage(driver);
    }

    public ProductDetailPage tapWishlist() {
        click(WISHLIST_BTN);
        return this;
    }

    public ProductDetailPage incrementQty() {
        click(QTY_INCREMENT);
        return this;
    }

    public ProductDetailPage decrementQty() {
        click(QTY_DECREMENT);
        return this;
    }

    public String getQuantity() {
        return getText(QTY_VALUE);
    }

    public boolean isAddToCartToastDisplayed() {
        return isDisplayed(CART_TOAST);
    }
}
