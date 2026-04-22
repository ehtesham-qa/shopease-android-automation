package com.shopease.pages;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;

public class SearchPage extends BasePage {

    private static final By SEARCH_INPUT      = By.id("com.shopease.app:id/et_search_input");
    private static final By SEARCH_BUTTON     = By.id("com.shopease.app:id/btn_search");
    private static final By RESULTS_LIST      = By.id("com.shopease.app:id/rv_search_results");
    private static final By RESULT_ITEM       = By.id("com.shopease.app:id/item_product_card");
    private static final By EMPTY_STATE       = By.id("com.shopease.app:id/ll_empty_state");
    private static final By EMPTY_STATE_TEXT  = By.id("com.shopease.app:id/tv_empty_state_msg");
    private static final By FILTER_BUTTON     = By.id("com.shopease.app:id/btn_filter");
    private static final By SORT_BUTTON       = By.id("com.shopease.app:id/btn_sort");
    private static final By PRICE_MIN_SLIDER  = By.id("com.shopease.app:id/rs_price_min");
    private static final By PRICE_MAX_SLIDER  = By.id("com.shopease.app:id/rs_price_max");
    private static final By APPLY_FILTER_BTN  = By.id("com.shopease.app:id/btn_apply_filter");
    private static final By RESULT_COUNT_TEXT = By.id("com.shopease.app:id/tv_result_count");

    public SearchPage(AndroidDriver driver) {
        super(driver);
    }

    public SearchPage typeQuery(String query) {
        type(SEARCH_INPUT, query);
        log.info("Typed search query: '{}'", query);
        return this;
    }

    public SearchPage tapSearch() {
        hideKeyboard();
        click(SEARCH_BUTTON);
        return this;
    }

    public SearchPage search(String query) {
        return typeQuery(query).tapSearch();
    }

    public List<WebElement> getSearchResults() {
        return driver.findElements(RESULT_ITEM);
    }

    public int getResultCount() {
        List<WebElement> results = getSearchResults();
        return results.size();
    }

    public String getResultCountText() {
        return getText(RESULT_COUNT_TEXT);
    }

    public boolean isEmptyStateDisplayed() {
        return isDisplayed(EMPTY_STATE);
    }

    public String getEmptyStateMessage() {
        return getText(EMPTY_STATE_TEXT);
    }

    public ProductDetailPage tapResultAt(int index) {
        List<WebElement> results = getSearchResults();
        results.get(index).click();
        return new ProductDetailPage(driver);
    }

    public SearchPage tapFilterButton() {
        click(FILTER_BUTTON);
        return this;
    }

    public SearchPage applyFilters() {
        click(APPLY_FILTER_BTN);
        return this;
    }
}
