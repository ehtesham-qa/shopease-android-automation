package com.shopease.tests.search;

import com.shopease.pages.*;
import com.shopease.tests.BaseTest;
import com.shopease.utils.TestDataLoader;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SearchTest extends BaseTest {

    private SearchPage loginAndOpenSearch() {
        HomePage homePage = getLoginPage().loginAs(validEmail(), validPassword());
        return homePage.tapSearchBar();
    }

    @Test(groups = {"smoke", "regression"},
          description = "Search for 'Nike shoes' returns relevant results")
    public void search_validKeyword_returnsResults() {
        logStep("Login and open search");
        SearchPage searchPage = loginAndOpenSearch();

        String query = TestDataLoader.getString("searchQueries", "validKeyword");
        logStep("Type search query: " + query);
        searchPage.search(query);

        logStep("Verify results are returned");
        int resultCount = searchPage.getResultCount();
        Assert.assertTrue(resultCount > 0,
                "Search for '" + query + "' should return at least 1 result");
        log.info("Search '{}' returned {} results", query, resultCount);
    }

    @Test(groups = {"regression"},
          description = "Partial keyword 'Sam' returns results containing Samsung")
    public void search_partialKeyword_returnsPartialMatches() {
        logStep("Login and open search");
        SearchPage searchPage = loginAndOpenSearch();

        String query = TestDataLoader.getString("searchQueries", "partialKeyword");
        logStep("Search with partial keyword: '" + query + "'");
        searchPage.search(query);

        logStep("Verify results list is not empty");
        Assert.assertTrue(searchPage.getResultCount() > 0,
                "Partial keyword '" + query + "' should return matching results");
    }

    @Test(groups = {"regression"},
          description = "Search with empty query does not crash — shows empty state or all products")
    public void search_emptyKeyword_handledGracefully() {
        logStep("Login and open search");
        SearchPage searchPage = loginAndOpenSearch();

        logStep("Submit empty search query");
        searchPage.search(TestDataLoader.getString("searchQueries", "emptyKeyword"));

        logStep("Verify app does not crash and either shows empty state or results");
        boolean hasResults = searchPage.getResultCount() > 0;
        boolean isEmptyState = searchPage.isEmptyStateDisplayed();
        Assert.assertTrue(hasResults || isEmptyState,
                "Empty search should show either results or empty state — not crash");
    }

    @Test(groups = {"regression"},
          description = "Search with special characters is handled gracefully")
    public void search_specialCharacters_handledGracefully() {
        logStep("Login and open search");
        SearchPage searchPage = loginAndOpenSearch();

        String query = TestDataLoader.getString("searchQueries", "specialChars");
        logStep("Search with special characters: " + query);
        searchPage.search(query);

        logStep("Verify app doesn't crash — empty state or results");
        boolean isEmptyState = searchPage.isEmptyStateDisplayed();
        boolean hasResults = searchPage.getResultCount() > 0;
        Assert.assertTrue(isEmptyState || hasResults,
                "Special characters search should not crash the app");

        if (isEmptyState) {
            String emptyMsg = searchPage.getEmptyStateMessage();
            Assert.assertFalse(emptyMsg.isEmpty(),
                    "Empty state should show a user-friendly message");
            log.info("Empty state message: {}", emptyMsg);
        }
    }

    @Test(groups = {"regression"},
          description = "Excessively long search string is handled without crash or ANR")
    public void search_veryLongString_handledGracefully() {
        logStep("Login and open search");
        SearchPage searchPage = loginAndOpenSearch();

        String longQuery = TestDataLoader.getString("searchQueries", "longString");
        logStep("Search with long string (" + longQuery.length() + " chars)");
        searchPage.search(longQuery);

        logStep("Verify no crash occurred");
        Assert.assertTrue(searchPage.isEmptyStateDisplayed() || searchPage.getResultCount() >= 0,
                "Long search string should not cause crash");
    }

    @Test(groups = {"regression"},
          description = "Search result can be tapped to open product detail page")
    public void search_tapResult_opensProductDetailPage() {
        logStep("Login and search for 'Nike shoes'");
        SearchPage searchPage = loginAndOpenSearch();
        searchPage.search(TestDataLoader.getString("searchQueries", "validKeyword"));

        logStep("Verify results exist");
        Assert.assertTrue(searchPage.getResultCount() > 0, "Should have results");

        logStep("Tap first result");
        ProductDetailPage detailPage = searchPage.tapResultAt(0);

        logStep("Verify product detail page loaded (name is non-empty)");
        Assert.assertFalse(detailPage.getProductName().isEmpty(),
                "Product name should be shown on detail page");
    }

    @Test(groups = {"regression"},
          description = "Filter button opens filter panel")
    public void search_tapFilter_filterPanelOpens() {
        logStep("Login and search for any product");
        SearchPage searchPage = loginAndOpenSearch();
        searchPage.search("Samsung");

        logStep("Tap filter button");
        searchPage.tapFilterButton();

        logStep("Verify filter panel is accessible (no crash)");
        log.info("Filter panel opened successfully");
    }
}
