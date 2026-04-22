package com.shopease.pages;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

public class HomePage extends BasePage {

    private static final By SEARCH_BAR       = By.id("com.shopease.app:id/et_search");
    private static final By CART_ICON        = By.id("com.shopease.app:id/iv_cart");
    private static final By CART_BADGE       = By.id("com.shopease.app:id/tv_cart_count");
    private static final By PROFILE_ICON     = By.id("com.shopease.app:id/iv_profile");
    private static final By ORDERS_NAV       = By.id("com.shopease.app:id/nav_orders");
    private static final By HOME_NAV         = By.id("com.shopease.app:id/nav_home");
    private static final By BANNER_CAROUSEL  = By.id("com.shopease.app:id/vp_banners");
    private static final By CATEGORIES_LIST  = By.id("com.shopease.app:id/rv_categories");
    private static final By FEATURED_SECTION = By.id("com.shopease.app:id/rv_featured_products");
    private static final By WELCOME_TEXT     = By.id("com.shopease.app:id/tv_greeting");
    private static final By NOTIFICATION_ICON = By.id("com.shopease.app:id/iv_notifications");

    public HomePage(AndroidDriver driver) {
        super(driver);
    }

    public boolean isHomePageDisplayed() {
        return isDisplayed(SEARCH_BAR);
    }

    public String getWelcomeText() {
        return getText(WELCOME_TEXT);
    }

    public String getCartBadgeCount() {
        return getText(CART_BADGE);
    }

    public SearchPage tapSearchBar() {
        click(SEARCH_BAR);
        return new SearchPage(driver);
    }

    public SearchPage searchFor(String query) {
        click(SEARCH_BAR);
        type(SEARCH_BAR, query);
        return new SearchPage(driver);
    }

    public CartPage tapCartIcon() {
        click(CART_ICON);
        return new CartPage(driver);
    }

    public ProfilePage tapProfileIcon() {
        click(PROFILE_ICON);
        return new ProfilePage(driver);
    }

    public OrderHistoryPage tapOrdersNav() {
        click(ORDERS_NAV);
        return new OrderHistoryPage(driver);
    }

    public boolean isBannerDisplayed() {
        return isDisplayed(BANNER_CAROUSEL);
    }

    public boolean isFeaturedSectionDisplayed() {
        return isDisplayed(FEATURED_SECTION);
    }

    public ProductListPage tapCategory(String categoryName) {
        click(By.xpath("//android.widget.TextView[@text='" + categoryName + "']"));
        return new ProductListPage(driver);
    }
}
