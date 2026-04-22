package com.shopease.pages;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class LoginPage extends BasePage {

    // Locators
    private static final By EMAIL_FIELD    = By.id("com.shopease.app:id/et_email");
    private static final By PASSWORD_FIELD = By.id("com.shopease.app:id/et_password");
    private static final By LOGIN_BUTTON   = By.id("com.shopease.app:id/btn_login");
    private static final By ERROR_MESSAGE  = By.id("com.shopease.app:id/tv_error");
    private static final By FORGOT_PWD     = By.id("com.shopease.app:id/tv_forgot_password");
    private static final By REGISTER_LINK  = By.id("com.shopease.app:id/tv_register");
    private static final By BIOMETRIC_BTN  = By.id("com.shopease.app:id/btn_biometric");
    private static final By SHOW_PWD_BTN   = By.id("com.shopease.app:id/ib_toggle_password");
    private static final By GOOGLE_SSO_BTN = By.id("com.shopease.app:id/btn_google_signin");
    private static final By PAGE_TITLE     = By.id("com.shopease.app:id/tv_welcome_title");

    public LoginPage(AndroidDriver driver) {
        super(driver);
    }

    public LoginPage enterEmail(String email) {
        type(EMAIL_FIELD, email);
        log.info("Entered email: {}", email);
        return this;
    }

    public LoginPage enterPassword(String password) {
        type(PASSWORD_FIELD, password);
        log.info("Entered password");
        return this;
    }

    public LoginPage tapShowPassword() {
        click(SHOW_PWD_BTN);
        return this;
    }

    public HomePage tapLogin() {
        hideKeyboard();
        click(LOGIN_BUTTON);
        log.info("Tapped Login button");
        return new HomePage(driver);
    }

    public LoginPage tapLoginExpectingError() {
        hideKeyboard();
        click(LOGIN_BUTTON);
        return this;
    }

    public String getErrorMessage() {
        return getText(ERROR_MESSAGE);
    }

    public ForgotPasswordPage tapForgotPassword() {
        click(FORGOT_PWD);
        return new ForgotPasswordPage(driver);
    }

    public RegisterPage tapRegisterLink() {
        click(REGISTER_LINK);
        return new RegisterPage(driver);
    }

    public HomePage tapBiometricLogin() {
        click(BIOMETRIC_BTN);
        log.info("Tapped biometric login");
        return new HomePage(driver);
    }

    public boolean isLoginPageDisplayed() {
        return isDisplayed(PAGE_TITLE);
    }

    public boolean isErrorDisplayed() {
        return isDisplayed(ERROR_MESSAGE);
    }

    // Fluent: enter credentials and login in one call
    public HomePage loginAs(String email, String password) {
        return enterEmail(email)
               .enterPassword(password)
               .tapLogin();
    }
}
