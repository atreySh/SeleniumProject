Feature: Login functionality for SauceDemo

  @validLogin
  Scenario: Login with valid credentials
    Given User is on SauceDemo login page
    When User enters username "standard_user" and password "secret_sauce"
    And Clicks on login button
    Then User should be redirected to the products page

  @invalidLogin
  Scenario: Login with invalid credentials
    Given User is on SauceDemo login page
    When User enters username "locked_out_user" and password "wrong_password"
    And Clicks on login button
    Then User should see an error message
