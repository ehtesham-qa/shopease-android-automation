package com.shopease.pages;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

public class ForgotPasswordPage extends BasePage {

    private static final By EMAIL_FIELD      = By.id("com.shopease.app:id/et_reset_email");
    private static final By SEND_LINK_BUTTON = By.id("com.shopease.app:id/btn_send_reset_link");
    private static final By SUCCESS_MSG      = By.id("com.shopease.app:id/tv_reset_success");
    private static final By ERROR_MSG        = By.id("com.shopease.app:id/tv_reset_error");
    private static final By BACK_BUTTON      = By.id("com.shopease.app:id/iv_back");

    public ForgotPasswordPage(AndroidDriver driver) {
        super(driver);
    }

    public ForgotPasswordPage enterEmail(String email) {
        type(EMAIL_FIELD, email);
        return this;
    }

    public ForgotPasswordPage tapSendResetLink() {
        hideKeyboard();
        click(SEND_LINK_BUTTON);
        log.info("Tapped send reset link");
        return this;
    }

    public boolean isSuccessMessageDisplayed() {
        return isDisplayed(SUCCESS_MSG);
    }

    public String getSuccessMessage() {
        return getText(SUCCESS_MSG);
    }

    public String getErrorMessage() {
        return getText(ERROR_MSG);
    }

    public LoginPage tapBack() {
        click(BACK_BUTTON);
        return new LoginPage(driver);
    }
}
