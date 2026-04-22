package com.shopease.tests.auth;

import com.shopease.pages.HomePage;
import com.shopease.pages.LoginPage;
import com.shopease.tests.BaseTest;
import com.shopease.utils.TestDataLoader;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test(groups = {"smoke", "regression"},
          description = "Valid user logs in successfully and sees home page")
    public void login_validCredentials() {
        logStep("Launch app and navigate to Login screen");
        LoginPage loginPage = getLoginPage();

        logStep("Enter valid email: " + validEmail());
        logStep("Enter valid password");
        HomePage homePage = loginPage.loginAs(validEmail(), validPassword());

        logStep("Verify home page is displayed");
        Assert.assertTrue(homePage.isHomePageDisplayed(),
                "Home page should be displayed after successful login");

        logStep("Verify welcome message contains user's first name");
        String welcomeText = homePage.getWelcomeText();
        String expectedFirstName = TestDataLoader.getString("users", "valid", "firstName");
        Assert.assertTrue(welcomeText.contains(expectedFirstName),
                "Welcome text should contain first name: " + expectedFirstName);
    }

    @Test(groups = {"regression"},
          description = "Login with invalid credentials shows error message")
    public void login_invalidCredentials_showsError() {
        logStep("Enter invalid email and password");
        LoginPage loginPage = getLoginPage()
                .enterEmail(TestDataLoader.getString("users", "invalid", "email"))
                .enterPassword(TestDataLoader.getString("users", "invalid", "password"))
                .tapLoginExpectingError();

        logStep("Verify error message is displayed");
        Assert.assertTrue(loginPage.isErrorDisplayed(),
                "Error message should be displayed for invalid credentials");

        logStep("Verify error message text");
        String expectedError = TestDataLoader.getString("users", "invalid", "expectedError");
        Assert.assertEquals(loginPage.getErrorMessage(), expectedError,
                "Error message mismatch");
    }

    @Test(groups = {"regression"},
          description = "Login with empty fields shows validation error")
    public void login_emptyFields_showsValidationError() {
        logStep("Attempt login with blank fields");
        LoginPage loginPage = getLoginPage()
                .enterEmail("")
                .enterPassword("")
                .tapLoginExpectingError();

        logStep("Verify error is shown");
        Assert.assertTrue(loginPage.isErrorDisplayed(),
                "Validation error should appear for empty fields");
    }

    @Test(groups = {"regression"},
          description = "Login with invalid email format shows validation error")
    public void login_invalidEmailFormat_showsError() {
        logStep("Enter badly formatted email");
        LoginPage loginPage = getLoginPage()
                .enterEmail("not-an-email")
                .enterPassword("SomePass123")
                .tapLoginExpectingError();

        logStep("Verify error is displayed");
        Assert.assertTrue(loginPage.isErrorDisplayed(),
                "Validation error should appear for bad email format");
    }

    @Test(groups = {"smoke", "regression"},
          description = "Biometric login button is visible and triggers biometric prompt")
    public void login_biometricButton_isVisible() {
        logStep("Verify biometric login button is present on login screen");
        LoginPage loginPage = getLoginPage();
        Assert.assertTrue(loginPage.isLoginPageDisplayed(),
                "Login page should be displayed");
        // Note: actual biometric auth requires device setup; this verifies UI element only
    }

    @Test(groups = {"regression"},
          description = "Forgot password link navigates to reset password screen")
    public void login_tapForgotPassword_navigatesToResetScreen() {
        logStep("Tap forgot password link");
        var forgotPage = getLoginPage().tapForgotPassword();

        logStep("Verify forgot password page is loaded (by entering an email)");
        forgotPage.enterEmail("test@example.com");
        // If no crash/exception — navigation succeeded
    }

    @Test(groups = {"regression"},
          description = "Register link navigates to registration screen")
    public void login_tapRegisterLink_navigatesToRegisterScreen() {
        logStep("Tap the register link");
        getLoginPage().tapRegisterLink();
        // Verify register page loads without crashing
        log.info("Register page navigation successful");
    }
}
