package com.automation.pages;


import org.openqa.selenium.By;


public class DictionaryPage extends BasePage{

    private final By buttonDictionary = By.xpath(
            "//android.widget.Button[@resource-id='com.automation.medikapp:id/btn_launch_dictionary']"
    );

    private By medicalDictionaryVisible(String text) {
        return By.xpath("//android.widget.TextView[@text='Medical Dictionary']");
    };

    private final By insertTerms = By.xpath(
            "//android.widget.EditText[@resource-id='com.automation.medikapp:id/et_search_term']"
    );

    private final By searchOption = By.xpath(
            "//androidx.recyclerview.widget.RecyclerView[@resource-id='com.automation.medikapp:id/rv_terms']/android.widget.FrameLayout[1]/android.widget.LinearLayout"
    );


    public void pressButtonDictionary() {
        click(buttonDictionary);
    }

    public boolean isMedicalDictionaryVisible(String expectedText ) {
        return isEnabled(medicalDictionaryVisible(expectedText));
    }

    public void typeInsertTerms(String terms) {
        type(insertTerms,terms );
    }

    public boolean areSearchOptionVisible (){
        return isEnabled(searchOption);
    }










}







