Feature: Valor Paytech Login

  Scenario: Successful login with valid credentials
    Given User is on the Valor Paytech login page
    When User enters valid username and password
    And Clicks the login button
    Then User should be logged in successfully