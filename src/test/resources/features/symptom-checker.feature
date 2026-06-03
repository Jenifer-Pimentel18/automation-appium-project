Feature: Symptom Checker

  Scenario: user goes to symptom checker and evaluate autocomplete function
    Given the user goes to Home App
    And the user enters the login "admin@medik.com" and password "12345"
    And the user press Symptom checker Options
    And the user press Star Symptom checker
    And the user accepts terms and conditions
    When the user types "fever" in symptoms chat
    Then the user can see the message "Fever on and off, " in autocomplete