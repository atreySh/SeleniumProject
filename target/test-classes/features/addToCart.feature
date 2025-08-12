Feature: Add to Cart Functionality

  Scenario: Add a product to the cart
    Given user logs in with username "standard_user" and password "secret_sauce"
    When user adds "Sauce Labs Backpack" to cart
    And user opens the cart
    Then "Sauce Labs Backpack" should be visible in the cart
