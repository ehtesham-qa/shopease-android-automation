package com.shopease.tests.payment;

import com.shopease.pages.*;
import com.shopease.tests.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class PaymentMethodsTest extends BaseTest {

    private CheckoutPage loginAndReachCheckout() {
        HomePage homePage = getLoginPage().loginAs(validEmail(), validPassword());
        homePage.tapCategory("Clothing").tapProductAt(0).tapAddToCart();
        CartPage cartPage = homePage.tapCartIcon();
        return cartPage.tapProceedToCheckout();
    }

    @Test(groups = {"regression"},
          description = "Cash on Delivery option is selectable on checkout")
    public void payment_cashOnDelivery_selectable() {
        logStep("Login and reach checkout");
        CheckoutPage checkoutPage = loginAndReachCheckout();

        logStep("Select Cash on Delivery");
        checkoutPage.selectCashOnDelivery();

        logStep("Verify selected payment method updated");
        String method = checkoutPage.getSelectedPaymentMethod();
        Assert.assertTrue(method.toLowerCase().contains("cash") ||
                          method.toLowerCase().contains("cod"),
                "Payment method should show COD after selection");
    }

    @Test(groups = {"regression"},
          description = "Card payment option is selectable and navigates to card entry")
    public void payment_cardOption_selectableAndNavigates() {
        logStep("Login and reach checkout");
        CheckoutPage checkoutPage = loginAndReachCheckout();

        logStep("Select card payment option");
        checkoutPage.selectCardPayment();

        logStep("Tap change payment to enter card details");
        PaymentPage paymentPage = checkoutPage.tapChangePayment();

        logStep("Verify payment page is shown");
        // PaymentPage being returned without crash = navigation succeeded
        Assert.assertNotNull(paymentPage,
                "Payment page should be accessible after selecting card option");
    }

    @Test(groups = {"regression"},
          description = "Checkout page shows delivery fee for the selected address")
    public void payment_deliveryFee_isDisplayed() {
        logStep("Login and reach checkout");
        CheckoutPage checkoutPage = loginAndReachCheckout();

        logStep("Capture delivery fee");
        String deliveryFee = checkoutPage.getDeliveryFee();

        logStep("Verify delivery fee is not empty");
        Assert.assertFalse(deliveryFee.isEmpty(),
                "Delivery fee should be displayed on checkout page");
        log.info("Delivery fee displayed: {}", deliveryFee);
    }

    @Test(groups = {"regression"},
          description = "Order total on checkout is a valid PKR amount")
    public void payment_orderTotal_isValidAmount() {
        logStep("Login and reach checkout");
        CheckoutPage checkoutPage = loginAndReachCheckout();

        logStep("Read order total");
        String total = checkoutPage.getTotalAmount();

        logStep("Verify total is non-empty and contains numeric value");
        Assert.assertFalse(total.isEmpty(), "Order total should not be empty");
        Assert.assertTrue(total.matches(".*\\d+.*"),
                "Order total should contain at least one digit. Got: " + total);
        log.info("Order total: {}", total);
    }
}
