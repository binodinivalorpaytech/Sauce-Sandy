Feature: Valor Paytech Login

  Scenario: Successful login with valid credentials
    Given User is on the Valor Paytech login page
    When User enters valid username and password
    And Clicks the login button
    Then User should be logged in successfully
 #Scenario 2   
# Feature: Navigate to Add Customer screen from User Management

  Scenario: Open Add Customer screen via User Management
    Given user is on Add Customer page
    When the user clicks on "User Management"
    And close the browser
    #And the user selects "Add Customer"
    #Then the "Add Customer" screen should be displayed   