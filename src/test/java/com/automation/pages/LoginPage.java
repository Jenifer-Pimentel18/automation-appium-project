package com.automation.pages;


import org.openqa.selenium.By;

import javax.xml.xpath.XPathExpression;

public class LoginPage extends BasePage {


    private final By inputEmail = By.xpath(
            "//android.widget.EditText[@resource-id='com.automation.medikapp:id/et_email']"
    );

    private final By inputPassword = By.xpath(
            "//android.widget.EditText[@resource-id='com.automation.medikapp:id/et_password']"
    );

    private final By buttonSingIn = By.xpath(
            "//android.widget.Button[@resource-id='com.automation.medikapp:id/btn_login']"
    );

    private By welcomeVisible(String text) {
        return By.xpath("//android.widget.TextView[@resource-id='com.automation.medikapp:id/tv_welcome']");
    };

    private By errorCredential(String text) {
        return By.xpath("//android.widget.TextView[@resource-id='com.automation.medikapp:id/tv_error']");
    };

    public void typeInputEmail(String email) {
        type(inputEmail, email);
    }

    public void typeInputPassword(String password) {
        type(inputPassword, password);
    }

    public void pressButtonSingIn() {
        click(buttonSingIn);
    }

    public void Login(String email,String password) {
        typeInputEmail(email);
        typeInputPassword(password);
        pressButtonSingIn();
    }

    public boolean isWelcomeVisible(String expectedText ) {
        return isEnabled(welcomeVisible(expectedText));
    }
    public boolean isErrorCredential(String expectedText ) {
        return isEnabled(errorCredential(expectedText));
    }
}

