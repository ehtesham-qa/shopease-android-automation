package com.shopease.pages;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

public class AddressPage extends BasePage {

    private static final By LINE1_FIELD    = By.id("com.shopease.app:id/et_address_line1");
    private static final By LINE2_FIELD    = By.id("com.shopease.app:id/et_address_line2");
    private static final By CITY_FIELD     = By.id("com.shopease.app:id/et_city");
    private static final By PROVINCE_FIELD = By.id("com.shopease.app:id/et_province");
    private static final By POSTAL_FIELD   = By.id("com.shopease.app:id/et_postal_code");
    private static final By LABEL_FIELD    = By.id("com.shopease.app:id/et_address_label");
    private static final By DEFAULT_CB     = By.id("com.shopease.app:id/cb_set_default");
    private static final By SAVE_BTN       = By.id("com.shopease.app:id/btn_save_address");
    private static final By ERROR_MSG      = By.id("com.shopease.app:id/tv_address_error");

    public AddressPage(AndroidDriver driver) {
        super(driver);
    }

    public AddressPage enterLine1(String line1) { type(LINE1_FIELD, line1); return this; }
    public AddressPage enterLine2(String line2) { type(LINE2_FIELD, line2); return this; }
    public AddressPage enterCity(String city)   { type(CITY_FIELD, city);   return this; }
    public AddressPage enterProvince(String p)  { type(PROVINCE_FIELD, p);  return this; }
    public AddressPage enterPostalCode(String pc){ type(POSTAL_FIELD, pc);  return this; }
    public AddressPage enterLabel(String label) { type(LABEL_FIELD, label); return this; }

    public AddressPage setAsDefault() {
        click(DEFAULT_CB);
        return this;
    }

    public CheckoutPage tapSave() {
        hideKeyboard();
        click(SAVE_BTN);
        log.info("Saved address");
        return new CheckoutPage(driver);
    }

    public String getErrorMessage() {
        return getText(ERROR_MSG);
    }
}
