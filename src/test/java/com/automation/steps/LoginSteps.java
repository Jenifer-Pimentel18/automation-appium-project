package com.automation.steps;

import com.automation.pages.LoginPage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import static org.junit.jupiter.api.Assertions.assertTrue;



public class LoginSteps {

    private final LoginPage LoginPage = new LoginPage();


    @When("the user enters the login {string} and password {string}")
    public void userEntersLogin(String email,String password) {LoginPage.Login(email,password);}

    @Then("the user can see the message {string} welcome")
    public void  userCanSeeMessageFromDashboardWelcome(String expectedText) {
       assertTrue(
               LoginPage.isWelcomeVisible(expectedText),
                "welcome, admin@medik.com"
       );
    }
    @Then("the user can see {string} the error message")
    public void  userCanSeeMessageErrorMessage(String expectedText) {
        assertTrue(
                LoginPage.isErrorCredential(expectedText),
                "Invalid credentials. Please try again"
        );
    }



}
