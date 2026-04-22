package com.shopease.pages;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

public class RegisterPage extends BasePage {

    private static final By FIRST_NAME_FIELD  = By.id("com.shopease.app:id/et_first_name");
    private static final By LAST_NAME_FIELD   = By.id("com.shopease.app:id/et_last_name");
    private static final By EMAIL_FIELD       = By.id("com.shopease.app:id/et_email");
    private static final By PHONE_FIELD       = By.id("com.shopease.app:id/et_phone");
    private static final By PASSWORD_FIELD    = By.id("com.shopease.app:id/et_password");
    private static final By CONFIRM_PWD_FIELD = By.id("com.shopease.app:id/et_confirm_password");
    private static final By DOB_FIELD         = By.id("com.shopease.app:id/et_dob");
    private static final By TERMS_CHECKBOX    = By.id("com.shopease.app:id/cb_terms");
    private static final By REGISTER_BUTTON   = By.id("com.shopease.app:id/btn_register");
    private static final By ERROR_MESSAGE     = By.id("com.shopease.app:id/tv_error");
    private static final By SUCCESS_DIALOG    = By.id("com.shopease.app:id/dialog_success");

    public RegisterPage(AndroidDriver driver) {
        super(driver);
    }

    public RegisterPage enterFirstName(String firstName) {
        type(FIRST_NAME_FIELD, firstName);
        return this;
    }

    public RegisterPage enterLastName(String lastName) {
        type(LAST_NAME_FIELD, lastName);
        return this;
    }

    public RegisterPage enterEmail(String email) {
        type(EMAIL_FIELD, email);
        return this;
    }

    public RegisterPage enterPhone(String phone) {
        type(PHONE_FIELD, phone);
        return this;
    }

    public RegisterPage enterPassword(String password) {
        type(PASSWORD_FIELD, password);
        return this;
    }

    public RegisterPage enterConfirmPassword(String password) {
        type(CONFIRM_PWD_FIELD, password);
        return this;
    }

    public RegisterPage enterDateOfBirth(String dob) {
        type(DOB_FIELD, dob);
        return this;
    }

    public RegisterPage acceptTerms() {
        click(TERMS_CHECKBOX);
        return this;
    }

    public LoginPage tapRegister() {
        hideKeyboard();
        click(REGISTER_BUTTON);
        log.info("Tapped Register button");
        return new LoginPage(driver);
    }

    public RegisterPage tapRegisterExpectingError() {
        hideKeyboard();
        click(REGISTER_BUTTON);
        return this;
    }

    public String getErrorMessage() {
        return getText(ERROR_MESSAGE);
    }

    public boolean isSuccessDialogDisplayed() {
        return isDisplayed(SUCCESS_DIALOG);
    }
}
