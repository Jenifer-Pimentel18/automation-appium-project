Feature: Medical Dictionary

  Scenario: User consults the medical dictionary
    Given the user goes to Home App
    And the user enters the login "admin@medik.com" and password "12345"
    And the user presses the Medical Dictionary button
    Then the user can see the message "Medical Dictionary" Medical

  Scenario: User consults the medical dictionary and search terms
    Given the user goes to Home App
    And the user enters the login "admin@medik.com" and password "12345"
    And the user presses the Medical Dictionary button
    When the user types "Asthma" in list of terms
    Then The user can see the results of their search
