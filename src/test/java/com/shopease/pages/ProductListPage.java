package com.shopease.pages;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;

public class ProductListPage extends BasePage {

    private static final By PRODUCT_CARDS  = By.id("com.shopease.app:id/item_product_card");
    private static final By PAGE_TITLE     = By.id("com.shopease.app:id/tv_category_title");
    private static final By SORT_BUTTON    = By.id("com.shopease.app:id/btn_sort");
    private static final By FILTER_BUTTON  = By.id("com.shopease.app:id/btn_filter");
    private static final By EMPTY_STATE    = By.id("com.shopease.app:id/ll_empty_state");

    public ProductListPage(AndroidDriver driver) {
        super(driver);
    }

    public String getPageTitle() {
        return getText(PAGE_TITLE);
    }

    public List<WebElement> getProducts() {
        return driver.findElements(PRODUCT_CARDS);
    }

    public ProductDetailPage tapProductAt(int index) {
        getProducts().get(index).click();
        return new ProductDetailPage(driver);
    }

    public boolean isEmptyStateDisplayed() {
        return isDisplayed(EMPTY_STATE);
    }
}
