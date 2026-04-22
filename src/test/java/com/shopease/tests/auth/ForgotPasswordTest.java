package com.shopease.tests.auth;

import com.shopease.pages.ForgotPasswordPage;
import com.shopease.tests.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ForgotPasswordTest extends BaseTest {

    @Test(groups = {"regression"},
          description = "Forgot password with registered email shows success message")
    public void forgotPassword_validEmail_showsSuccess() {
        logStep("Navigate to Forgot Password screen");
        ForgotPasswordPage forgotPage = getLoginPage().tapForgotPassword();

        logStep("Enter registered email: " + validEmail());
        forgotPage.enterEmail(validEmail()).tapSendResetLink();

        logStep("Verify success message displayed");
        Assert.assertTrue(forgotPage.isSuccessMessageDisplayed(),
                "Success message should appear after valid email submission");

        String msg = forgotPage.getSuccessMessage();
        Assert.assertTrue(msg.contains("reset") || msg.contains("email"),
                "Success message should mention reset or email. Got: " + msg);
    }

    @Test(groups = {"regression"},
          description = "Forgot password with unregistered email shows error")
    public void forgotPassword_unregisteredEmail_showsError() {
        logStep("Navigate to Forgot Password screen");
        ForgotPasswordPage forgotPage = getLoginPage().tapForgotPassword();

        logStep("Enter an email that is not in the system");
        forgotPage.enterEmail("nobody@nowhere-fake.com").tapSendResetLink();

        logStep("Verify error message shown");
        Assert.assertFalse(forgotPage.getErrorMessage().isEmpty(),
                "Error message should appear for unregistered email");
    }

    @Test(groups = {"regression"},
          description = "Forgot password with empty email shows validation error")
    public void forgotPassword_emptyEmail_showsValidation() {
        logStep("Navigate to Forgot Password screen");
        ForgotPasswordPage forgotPage = getLoginPage().tapForgotPassword();

        logStep("Tap send without entering email");
        forgotPage.tapSendResetLink();

        logStep("Verify error shown");
        Assert.assertFalse(forgotPage.getErrorMessage().isEmpty(),
                "Validation error should appear for empty email field");
    }

    @Test(groups = {"regression"},
          description = "Back button from forgot password returns to login screen")
    public void forgotPassword_tapBack_returnsToLogin() {
        logStep("Navigate to Forgot Password and tap back");
        var loginPage = getLoginPage().tapForgotPassword().tapBack();

        logStep("Verify login page is shown again");
        Assert.assertTrue(loginPage.isLoginPageDisplayed(),
                "Login page should be shown after tapping back");
    }
}
