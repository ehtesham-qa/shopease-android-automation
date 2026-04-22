package com.shopease.pages;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

public class ProfilePage extends BasePage {

    private static final By USER_NAME       = By.id("com.shopease.app:id/tv_profile_name");
    private static final By USER_EMAIL      = By.id("com.shopease.app:id/tv_profile_email");
    private static final By EDIT_PROFILE    = By.id("com.shopease.app:id/btn_edit_profile");
    private static final By AVATAR_IMAGE    = By.id("com.shopease.app:id/iv_avatar");
    private static final By CHANGE_AVATAR   = By.id("com.shopease.app:id/tv_change_photo");
    private static final By FIRST_NAME      = By.id("com.shopease.app:id/et_profile_first_name");
    private static final By LAST_NAME       = By.id("com.shopease.app:id/et_profile_last_name");
    private static final By PHONE           = By.id("com.shopease.app:id/et_profile_phone");
    private static final By SAVE_BTN        = By.id("com.shopease.app:id/btn_save_profile");
    private static final By SUCCESS_TOAST   = By.id("com.shopease.app:id/toast_profile_saved");
    private static final By LOGOUT_BTN      = By.id("com.shopease.app:id/btn_logout");
    private static final By ERROR_MSG       = By.id("com.shopease.app:id/tv_profile_error");

    public ProfilePage(AndroidDriver driver) {
        super(driver);
    }

    public String getUserName()  { return getText(USER_NAME);  }
    public String getUserEmail() { return getText(USER_EMAIL); }

    public ProfilePage tapEditProfile() {
        click(EDIT_PROFILE);
        return this;
    }

    public ProfilePage updateFirstName(String name) {
        type(FIRST_NAME, name);
        return this;
    }

    public ProfilePage updateLastName(String name) {
        type(LAST_NAME, name);
        return this;
    }

    public ProfilePage updatePhone(String phone) {
        type(PHONE, phone);
        return this;
    }

    public ProfilePage tapSave() {
        hideKeyboard();
        click(SAVE_BTN);
        log.info("Saved profile changes");
        return this;
    }

    public boolean isSuccessToastDisplayed() {
        return isDisplayed(SUCCESS_TOAST);
    }

    public String getErrorMessage() {
        return getText(ERROR_MSG);
    }

    public LoginPage tapLogout() {
        click(LOGOUT_BTN);
        log.info("Logged out");
        return new LoginPage(driver);
    }

    public ProfilePage tapChangeAvatar() {
        click(CHANGE_AVATAR);
        return this;
    }
}
