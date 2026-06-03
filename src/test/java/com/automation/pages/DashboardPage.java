package com.automation.pages;


import org.openqa.selenium.By;

public class DashboardPage extends BasePage{

    private final By buttonDashboard = By.xpath(
            "//android.widget.Button[@resource-id='com.automation.medikapp:id/btn_launch_dashboard']"
    );

    private By userDashboardVisible(String text) {
        return By.xpath("//android.widget.TextView[@text='User Dashboard']");
    };

    private final By personalInformation = By.xpath(
            "//android.widget.ScrollView/android.widget.LinearLayout/android.widget.FrameLayout[1]/android.widget.LinearLayout"
    );


    public void pressButtonDashboard() {
        click(buttonDashboard);
    }

    public boolean isDashboardVisible(String expectedText ) {
        return isEnabled(userDashboardVisible(expectedText));
    }

    public boolean arePersonalInformationVisible() {
        return isEnabled(personalInformation);
    }










}
