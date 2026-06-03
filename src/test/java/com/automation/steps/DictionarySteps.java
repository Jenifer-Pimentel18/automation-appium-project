package com.automation.steps;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import com.automation.pages.DictionaryPage;
import com.automation.pages.LoginPage;
import static org.junit.jupiter.api.Assertions.assertTrue;


public class DictionarySteps {

    private final DictionaryPage DictionaryPage = new DictionaryPage();

    @And("the user presses the Medical Dictionary button")
    public void userPressesDictionaryButton() {
        DictionaryPage.pressButtonDictionary();
    }

    @Then("the user can see the message {string} Medical")
    public void  userCanSeeMessageFromDashboardMedical(String expectedText) {
        assertTrue(
                DictionaryPage.isMedicalDictionaryVisible(expectedText),
                "Medical Dictionary"
        );
    }

    @When("the user types {string} in list of terms")
    public void  userTypeListTerms(String terms){
        DictionaryPage.typeInsertTerms(terms);
    }

    @Then("The user can see the results of their search")
    public void  userCanSeeMessageFromResultsSearch() {
        assertTrue(
                DictionaryPage.areSearchOptionVisible(),
                "The terms were not found"
        );
    }








}
