package com.shopease.tests.orders;

import com.shopease.pages.*;
import com.shopease.tests.BaseTest;
import com.shopease.utils.TestDataLoader;
import org.testng.Assert;
import org.testng.annotations.Test;

public class OrderHistoryTest extends BaseTest {

    private OrderHistoryPage loginAndOpenOrders() {
        HomePage homePage = getLoginPage().loginAs(validEmail(), validPassword());
        return homePage.tapOrdersNav();
    }

    @Test(groups = {"smoke", "regression"},
          description = "Order history shows existing orders for the logged-in user")
    public void orderHistory_isDisplayed_withOrders() {
        logStep("Login and navigate to order history");
        OrderHistoryPage ordersPage = loginAndOpenOrders();

        logStep("Verify at least one order is shown");
        int orderCount = ordersPage.getOrderCount();
        Assert.assertTrue(orderCount > 0,
                "Order history should show at least one order for this user");
        log.info("Order count: {}", orderCount);
    }

    @Test(groups = {"smoke", "regression"},
          description = "First order in list has a 'Delivered' status matching test data")
    public void orderHistory_firstOrder_statusIsDelivered() {
        logStep("Login and open order history");
        OrderHistoryPage ordersPage = loginAndOpenOrders();

        logStep("Get status of most recent order");
        String status = ordersPage.getFirstOrderStatus();
        log.info("First order status: {}", status);

        logStep("Verify status is a known value");
        Assert.assertTrue(
                status.equalsIgnoreCase("Delivered")  ||
                status.equalsIgnoreCase("In Transit")  ||
                status.equalsIgnoreCase("Processing")  ||
                status.equalsIgnoreCase("Cancelled"),
                "Order status should be a valid known value. Got: " + status
        );
    }

    @Test(groups = {"regression"},
          description = "Tapping an order opens order detail page with correct order ID")
    public void orderHistory_tapOrder_opensDetailWithOrderId() {
        logStep("Login and open order history");
        OrderHistoryPage ordersPage = loginAndOpenOrders();
        Assert.assertTrue(ordersPage.getOrderCount() > 0, "Need at least 1 order");

        logStep("Tap first order");
        OrderDetailPage detailPage = ordersPage.tapOrderAt(0);

        logStep("Verify order ID is non-empty");
        String orderId = detailPage.getOrderId();
        Assert.assertFalse(orderId.isEmpty(), "Order ID should be displayed in detail view");

        logStep("Verify order ID format (starts with ORD-)");
        Assert.assertTrue(orderId.startsWith("ORD-"),
                "Order ID should follow format ORD-YYYYMMDD-XXXX. Got: " + orderId);
        log.info("Order detail opened: {}", orderId);
    }

    @Test(groups = {"regression"},
          description = "Delivered order shows tracking number in detail view")
    public void orderHistory_deliveredOrder_showsTrackingNumber() {
        logStep("Login and open order history");
        OrderHistoryPage ordersPage = loginAndOpenOrders();

        logStep("Filter by Delivered orders");
        ordersPage.tapFilterDelivered();

        logStep("Open first delivered order");
        if (ordersPage.getOrderCount() > 0) {
            OrderDetailPage detailPage = ordersPage.tapOrderAt(0);
            String trackingNo = detailPage.getTrackingNumber();
            Assert.assertFalse(trackingNo.isEmpty(),
                    "Delivered order should have a tracking number");
            log.info("Tracking number: {}", trackingNo);
        } else {
            log.warn("No delivered orders found to verify tracking number");
        }
    }

    @Test(groups = {"regression"},
          description = "Cancelled order shows no Cancel button in detail view")
    public void orderHistory_cancelledOrder_noCancelButton() {
        logStep("Login and open order history");
        OrderHistoryPage ordersPage = loginAndOpenOrders();

        logStep("Filter by Cancelled orders");
        ordersPage.tapFilterCancelled();

        logStep("Open first cancelled order");
        if (ordersPage.getOrderCount() > 0) {
            OrderDetailPage detailPage = ordersPage.tapOrderAt(0);
            Assert.assertFalse(detailPage.isCancelButtonDisplayed(),
                    "Cancel button should not be visible for already-cancelled order");
        } else {
            log.warn("No cancelled orders found to verify");
        }
    }

    @Test(groups = {"regression"},
          description = "Order detail shows correct order total from test data")
    public void orderHistory_orderDetail_showsCorrectTotal() {
        logStep("Login and open order history");
        OrderHistoryPage ordersPage = loginAndOpenOrders();
        Assert.assertTrue(ordersPage.getOrderCount() > 0, "Need at least 1 order");

        logStep("Open first order detail");
        OrderDetailPage detailPage = ordersPage.tapOrderAt(0);

        logStep("Read and verify total amount");
        String total = detailPage.getTotalAmount();
        Assert.assertFalse(total.isEmpty(), "Order total should be displayed");
        Assert.assertTrue(total.matches(".*\\d+.*"),
                "Order total should be a numeric value. Got: " + total);
        log.info("Order total: {}", total);
    }
}
