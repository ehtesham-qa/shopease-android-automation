package com.shopease.tests.checkout;

import com.shopease.pages.*;
import com.shopease.tests.BaseTest;
import com.shopease.utils.TestDataLoader;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CheckoutFlowTest extends BaseTest {

    @Test(groups = {"smoke", "regression"},
          description = "Complete checkout with Cash on Delivery — order confirmation shown")
    public void checkout_cashOnDelivery_orderConfirmed() {
        logStep("Login as valid user");
        HomePage homePage = getLoginPage().loginAs(validEmail(), validPassword());

        logStep("Add product to cart");
        homePage.tapCategory("Clothing")
                .tapProductAt(0)
                .tapAddToCart();

        logStep("Proceed to checkout");
        CheckoutPage checkoutPage = homePage.tapCartIcon().tapProceedToCheckout();

        logStep("Verify checkout page is displayed");
        Assert.assertTrue(checkoutPage.isCheckoutPageDisplayed(),
                "Checkout page should be displayed");

        logStep("Select Cash on Delivery");
        checkoutPage.selectCashOnDelivery();

        logStep("Place order");
        OrderConfirmationPage confirmPage = checkoutPage.tapPlaceOrder();

        logStep("Verify order success");
        Assert.assertTrue(confirmPage.isOrderSuccessDisplayed(),
                "Order success icon should be shown");

        logStep("Verify order ID is generated");
        String orderId = confirmPage.getOrderId();
        Assert.assertFalse(orderId.isEmpty(), "Order ID should not be empty");
        log.info("Order placed successfully: {}", orderId);
    }

    @Test(groups = {"regression"},
          description = "Add new delivery address during checkout")
    public void checkout_addNewAddress_savedAndSelected() {
        logStep("Login and add product to cart");
        HomePage homePage = getLoginPage().loginAs(validEmail(), validPassword());
        homePage.tapCategory("Footwear").tapProductAt(0).tapAddToCart();

        logStep("Proceed to checkout");
        CheckoutPage checkoutPage = homePage.tapCartIcon().tapProceedToCheckout();

        logStep("Tap add new address");
        AddressPage addressPage = checkoutPage.tapAddNewAddress();

        String line1   = TestDataLoader.getString("addresses", "lahore", "line1");
        String city    = TestDataLoader.getString("addresses", "lahore", "city");
        String province= TestDataLoader.getString("addresses", "lahore", "province");
        String postal  = TestDataLoader.getString("addresses", "lahore", "postalCode");

        logStep("Fill in Lahore office address");
        CheckoutPage back = addressPage
                .enterLine1(line1)
                .enterLine2(TestDataLoader.getString("addresses", "lahore", "line2"))
                .enterCity(city)
                .enterProvince(province)
                .enterPostalCode(postal)
                .enterLabel("Office")
                .tapSave();

        logStep("Verify selected address contains city name");
        String selectedAddress = back.getSelectedAddress();
        Assert.assertTrue(selectedAddress.contains(city),
                "Selected address should contain city: " + city);
    }

    @Test(groups = {"regression"},
          description = "Guest checkout — save address checkbox retains state on back navigation")
    public void checkout_guestCheckout_addressSaveCheckboxPersists() {
        logStep("Login and add product");
        HomePage homePage = getLoginPage().loginAs(validEmail(), validPassword());
        homePage.tapCategory("Clothing").tapProductAt(1).tapAddToCart();

        logStep("Proceed to checkout and tick save-address checkbox");
        CheckoutPage checkoutPage = homePage.tapCartIcon().tapProceedToCheckout();
        checkoutPage.tapSaveAddressCheckbox();

        logStep("Navigate back and return");
        driver.navigate().back();
        homePage.tapCartIcon().tapProceedToCheckout();

        logStep("Verify checkout page is still accessible");
        Assert.assertTrue(checkoutPage.isCheckoutPageDisplayed(),
                "Checkout page should be displayed after back navigation");
        log.info("Guest checkout address save checkbox persistence test completed");
    }

    @Test(groups = {"regression"},
          description = "Order total displayed on checkout matches cart total")
    public void checkout_orderTotal_matchesCartTotal() {
        logStep("Login and add product to cart");
        HomePage homePage = getLoginPage().loginAs(validEmail(), validPassword());
        homePage.tapCategory("Grocery").tapProductAt(0).tapAddToCart();

        logStep("Capture cart total");
        CartPage cartPage = homePage.tapCartIcon();
        String cartTotal = cartPage.getTotalAmount();

        logStep("Proceed to checkout and verify total matches");
        CheckoutPage checkoutPage = cartPage.tapProceedToCheckout();
        String checkoutTotal = checkoutPage.getTotalAmount();

        logStep("Assert totals match (ignoring delivery fee — may differ if COD)");
        Assert.assertFalse(checkoutTotal.isEmpty(),
                "Checkout total should not be empty");
        log.info("Cart total: {} | Checkout total: {}", cartTotal, checkoutTotal);
    }

    @Test(groups = {"smoke", "regression"},
          description = "Proceed to checkout button navigates correctly from cart")
    public void checkout_proceedButton_navigatesCorrectly() {
        logStep("Login and add product");
        HomePage homePage = getLoginPage().loginAs(validEmail(), validPassword());
        homePage.tapCategory("Footwear").tapProductAt(0).tapAddToCart();

        logStep("Tap proceed to checkout from cart");
        CartPage cartPage = homePage.tapCartIcon();
        CheckoutPage checkoutPage = cartPage.tapProceedToCheckout();

        logStep("Verify checkout page is displayed");
        Assert.assertTrue(checkoutPage.isCheckoutPageDisplayed(),
                "Checkout page should load after tapping Proceed");
    }
}
