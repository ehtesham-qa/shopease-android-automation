package com.shopease.pages;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

public class PaymentPage extends BasePage {

    private static final By CARD_NUMBER_FIELD = By.id("com.shopease.app:id/et_card_number");
    private static final By CARD_HOLDER_FIELD = By.id("com.shopease.app:id/et_card_holder");
    private static final By EXPIRY_FIELD      = By.id("com.shopease.app:id/et_expiry");
    private static final By CVV_FIELD         = By.id("com.shopease.app:id/et_cvv");
    private static final By SAVE_CARD_CB      = By.id("com.shopease.app:id/cb_save_card");
    private static final By ADD_CARD_BTN      = By.id("com.shopease.app:id/btn_add_card");
    private static final By ERROR_MSG         = By.id("com.shopease.app:id/tv_card_error");
    private static final By SAVED_CARDS_LIST  = By.id("com.shopease.app:id/rv_saved_cards");
    private static final By CARD_DETECTED_ICON = By.id("com.shopease.app:id/iv_card_type");

    public PaymentPage(AndroidDriver driver) {
        super(driver);
    }

    public PaymentPage enterCardNumber(String number) {
        type(CARD_NUMBER_FIELD, number);
        return this;
    }

    public PaymentPage enterCardHolder(String name) {
        type(CARD_HOLDER_FIELD, name);
        return this;
    }

    public PaymentPage enterExpiry(String expiry) {
        type(EXPIRY_FIELD, expiry);
        return this;
    }

    public PaymentPage enterCvv(String cvv) {
        type(CVV_FIELD, cvv);
        return this;
    }

    public PaymentPage tapSaveCard() {
        click(SAVE_CARD_CB);
        return this;
    }

    public CheckoutPage tapAddCard() {
        hideKeyboard();
        click(ADD_CARD_BTN);
        log.info("Tapped Add Card");
        return new CheckoutPage(driver);
    }

    public PaymentPage tapAddCardExpectingError() {
        hideKeyboard();
        click(ADD_CARD_BTN);
        return this;
    }

    public String getErrorMessage() {
        return getText(ERROR_MSG);
    }

    public boolean isCardTypeIconDisplayed() {
        return isDisplayed(CARD_DETECTED_ICON);
    }

    // Fluent helper
    public CheckoutPage addCard(String number, String holder, String expiry, String cvv) {
        return enterCardNumber(number)
               .enterCardHolder(holder)
               .enterExpiry(expiry)
               .enterCvv(cvv)
               .tapAddCard();
    }
}
