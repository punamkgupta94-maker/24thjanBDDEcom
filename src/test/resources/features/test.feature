Feature: Ecom Login
  Scenario: Verify valid login
    Given user enters username
    When user enters password
    And user clicks on login button
    Then user should navigate to dashboard

