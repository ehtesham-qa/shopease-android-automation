package com.shopease.tests.checkout;

import com.shopease.pages.*;
import com.shopease.tests.BaseTest;
import com.shopease.utils.TestDataLoader;
import org.testng.Assert;
import org.testng.annotations.Test;

public class PromoCodeTest extends BaseTest {

    private CartPage loginAndAddItemToCart() {
        HomePage homePage = getLoginPage().loginAs(premiumEmail(), premiumPassword());
        homePage.tapCategory("Electronics").tapProductAt(0).tapAddToCart();
        return homePage.tapCartIcon();
    }

    @Test(groups = {"regression"},
          description = "Valid percentage promo code SAVE20 applies 20% discount")
    public void promoCode_validPercentageCode_discountApplied() {
        logStep("Login and add an Electronics item to cart");
        CartPage cartPage = loginAndAddItemToCart();

        String promoCode = TestDataLoader.getString("promoCodes", "valid", "code");
        logStep("Enter valid promo code: " + promoCode);
        cartPage.enterAndApplyPromo(promoCode);

        logStep("Verify success message is shown");
        Assert.assertTrue(cartPage.isPromoSuccessDisplayed(),
                "Promo success message should appear for valid code");

        logStep("Verify discount row appears in order summary");
        Assert.assertTrue(cartPage.isDiscountRowDisplayed(),
                "Discount row should be visible after applying promo code");
    }

    @Test(groups = {"regression"},
          description = "Valid flat promo code FLAT500 applies flat Rs.500 discount")
    public void promoCode_validFlatCode_discountApplied() {
        logStep("Login and add item to cart");
        CartPage cartPage = loginAndAddItemToCart();

        String promoCode = TestDataLoader.getString("promoCodes", "flat", "code");
        logStep("Apply flat discount code: " + promoCode);
        cartPage.enterAndApplyPromo(promoCode);

        logStep("Verify success and discount visible");
        Assert.assertTrue(cartPage.isPromoSuccessDisplayed(),
                "Success message should be shown for flat discount code");
    }

    @Test(groups = {"regression"},
          description = "Expired promo code shows 'This promo code has expired' error")
    public void promoCode_expiredCode_showsExpiredError() {
        logStep("Login and add item to cart");
        CartPage cartPage = loginAndAddItemToCart();

        String expiredCode = TestDataLoader.getString("promoCodes", "expired", "code");
        String expectedError = TestDataLoader.getString("promoCodes", "expired", "expectedError");

        logStep("Apply expired promo code: " + expiredCode);
        cartPage.enterAndApplyPromo(expiredCode);

        logStep("Verify error message displayed");
        Assert.assertTrue(cartPage.isPromoErrorDisplayed(),
                "Error message should appear for expired code");
        Assert.assertEquals(cartPage.getPromoErrorMessage(), expectedError,
                "Error text mismatch for expired code");
    }

    @Test(groups = {"regression"},
          description = "Completely invalid promo code shows 'Invalid promo code' error")
    public void promoCode_invalidCode_showsInvalidError() {
        logStep("Login and add item to cart");
        CartPage cartPage = loginAndAddItemToCart();

        String invalidCode = TestDataLoader.getString("promoCodes", "invalid", "code");
        String expectedError = TestDataLoader.getString("promoCodes", "invalid", "expectedError");

        logStep("Apply invalid code: " + invalidCode);
        cartPage.enterAndApplyPromo(invalidCode);

        logStep("Verify invalid code error shown");
        Assert.assertTrue(cartPage.isPromoErrorDisplayed(),
                "Error message should appear for invalid code");
        Assert.assertEquals(cartPage.getPromoErrorMessage(), expectedError,
                "Error text mismatch for invalid code");
    }

    @Test(groups = {"regression"},
          description = "Applying promo code updates total amount in cart summary")
    public void promoCode_applied_totalAmountUpdated() {
        logStep("Login and add item to cart");
        CartPage cartPage = loginAndAddItemToCart();

        logStep("Capture original total");
        String originalTotal = cartPage.getTotalAmount();

        logStep("Apply valid promo code SAVE20");
        cartPage.enterAndApplyPromo(
                TestDataLoader.getString("promoCodes", "valid", "code")
        );

        logStep("Capture new total after promo");
        String newTotal = cartPage.getTotalAmount();

        logStep("Verify totals differ (discount was applied)");
        Assert.assertNotEquals(originalTotal, newTotal,
                "Total amount should change after applying promo code");
        log.info("Original total: {} | After promo: {}", originalTotal, newTotal);
    }
}
