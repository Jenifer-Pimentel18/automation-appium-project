Feature: User Login

  Scenario: user with valid credentials
    Given the user goes to Home App
    When the user enters the login "admin@medik.com" and password "12345"
    Then the user can see the message "welcome, admin@medik.com" welcome

  Scenario: user with invalid credentials
    Given the user goes to Home App
    When the user enters the login "admin@medik.com" and password "12345*55"
    Then the user can see "Invalid credentials. Please try again" the error message