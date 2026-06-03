Feature: User Dashboard

  Scenario: User consults the Dashboard
    Given the user goes to Home App
    And the user enters the login "admin@medik.com" and password "12345"
    And the user presses the User Dashboard button
    And the user can see the message " User Dashboard"
    Then The user can see the Personal Information