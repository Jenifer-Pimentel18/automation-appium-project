package com.automation.pages;

import org.openqa.selenium.By;

public class SymptomCheckerPage extends BasePage {

    private final By symptomCheckerButton = By.xpath(
            "//android.widget.Button[@resource-id='com.automation.medikapp:id/btn_launch_mediktor_symptom_checker']"
    );

    private final By starSymptomCheckerButton = By.xpath(
            "//android.widget.Button[@resource-id='com.automation.medikapp:id/btn_start_checker']"
    );


    private final By privacyCheckBox = By.xpath(
            "//android.widget.CheckBox[@text='I have read and accept the Privacy Policy.']"
    );

    private final By termsCheckBox = By.xpath(
            "//android.widget.CheckBox[@text='I have read and understood the Legal Terms and Conditions.']"
    );

    private final By continueButton = By.xpath(
            "//android.widget.Button[@resource-id='com.automation.medikapp:id/btn_continue']"
    );

    private final By chatInput = By.className(
            "android.widget.EditText"
    );

    private By autocompleteOption(String text) {
        return By.xpath("//android.widget.Button[@content-desc='" +text+"']"); };


    public void pressSymptomCheckerButton() {
        click(symptomCheckerButton);
    }
    public void pressStarSymptomCheckerButton() {
        click(starSymptomCheckerButton);
    }
    public void acceptTermsAndConditions() {
        click(privacyCheckBox);
        click(termsCheckBox);
        click(continueButton);
    }

    public void typeSymptom(String symptom) {
        type(chatInput, symptom);
    }

    public boolean isAutocompleteOptionVisible(String expectedText ) {
        return isEnabled(autocompleteOption(expectedText));
    }


}
