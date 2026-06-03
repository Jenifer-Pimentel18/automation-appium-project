package com.automation.steps;
import com.automation.pages.DashboardPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import com.automation.pages.DictionaryPage;
import com.automation.pages.LoginPage;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class DashboardSteps {

    private final DashboardPage DashboardPage = new DashboardPage();

    @When ("the user presses the User Dashboard button")
    public void userPressesDashboardButton() {
        DashboardPage.pressButtonDashboard();
    }

    @And("the user can see the message {string}")
    public void  userCanSeeMessageFromDashboard(String expectedText) {
        assertTrue(
                DashboardPage.isDashboardVisible(expectedText),
                "User Dashboard"
        );
    }

    @Then("The user can see the Personal Information")
    public void  userCanSeePersonalInformation() {
        assertTrue(
                DashboardPage.arePersonalInformationVisible(),
                "The terms were not found"
        );
    }
}
