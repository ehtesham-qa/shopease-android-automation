package com.shopease.tests.auth;

import com.shopease.pages.RegisterPage;
import com.shopease.tests.BaseTest;
import com.shopease.utils.TestDataLoader;
import org.testng.Assert;
import org.testng.annotations.Test;

public class RegisterTest extends BaseTest {

    @Test(groups = {"regression"},
          description = "New user can register with valid details")
    public void register_withValidDetails_succeeds() {
        logStep("Navigate to Register screen");
        RegisterPage registerPage = getLoginPage().tapRegisterLink();

        String email    = TestDataLoader.getString("users", "newRegistration", "email");
        String firstName= TestDataLoader.getString("users", "newRegistration", "firstName");
        String lastName = TestDataLoader.getString("users", "newRegistration", "lastName");
        String phone    = TestDataLoader.getString("users", "newRegistration", "phone");
        String password = TestDataLoader.getString("users", "newRegistration", "password");
        String dob      = TestDataLoader.getString("users", "newRegistration", "dateOfBirth");

        logStep("Fill in registration form: " + email);
        registerPage
                .enterFirstName(firstName)
                .enterLastName(lastName)
                .enterEmail(email)
                .enterPhone(phone)
                .enterPassword(password)
                .enterConfirmPassword(password)
                .enterDateOfBirth(dob)
                .acceptTerms();

        logStep("Submit registration form");
        registerPage.tapRegister();

        logStep("Verify registration success — redirected to login");
        // After successful registration app should redirect to login
        Assert.assertTrue(getLoginPage().isLoginPageDisplayed(),
                "Should return to login page after successful registration");
    }

    @Test(groups = {"regression"},
          description = "Register with mismatched passwords shows error")
    public void register_passwordMismatch_showsError() {
        logStep("Navigate to Register screen");
        RegisterPage registerPage = getLoginPage().tapRegisterLink();

        logStep("Enter mismatched passwords");
        RegisterPage result = registerPage
                .enterFirstName("Test")
                .enterLastName("User")
                .enterEmail("mismatch@test.com")
                .enterPhone("+92-300-0000000")
                .enterPassword("Password@123")
                .enterConfirmPassword("Different@456")
                .acceptTerms()
                .tapRegisterExpectingError();

        logStep("Verify error is shown");
        Assert.assertTrue(result.getErrorMessage().toLowerCase().contains("password"),
                "Error should mention password mismatch");
    }

    @Test(groups = {"regression"},
          description = "Register without accepting terms shows error")
    public void register_withoutTerms_showsError() {
        logStep("Navigate to Register screen");
        RegisterPage registerPage = getLoginPage().tapRegisterLink();

        logStep("Fill in form but skip terms acceptance");
        RegisterPage result = registerPage
                .enterFirstName("Noor")
                .enterLastName("Fatima")
                .enterEmail("noor.fatima@test.com")
                .enterPhone("+92-321-1111111")
                .enterPassword("NoorPass@2024")
                .enterConfirmPassword("NoorPass@2024")
                .tapRegisterExpectingError();

        logStep("Verify error about terms");
        Assert.assertFalse(result.getErrorMessage().isEmpty(),
                "Error should be shown when terms not accepted");
    }

    @Test(groups = {"regression"},
          description = "Register with existing email shows duplicate error")
    public void register_existingEmail_showsDuplicateError() {
        logStep("Navigate to Register screen");
        RegisterPage registerPage = getLoginPage().tapRegisterLink();

        logStep("Attempt registration with already-registered email");
        RegisterPage result = registerPage
                .enterFirstName("Ali")
                .enterLastName("Hassan")
                .enterEmail(validEmail())   // already registered
                .enterPhone("+92-300-9999999")
                .enterPassword("AliPass@2024")
                .enterConfirmPassword("AliPass@2024")
                .acceptTerms()
                .tapRegisterExpectingError();

        logStep("Verify duplicate email error");
        Assert.assertFalse(result.getErrorMessage().isEmpty(),
                "Duplicate email error should be shown");
    }
}
