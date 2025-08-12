Feature: End to End Order Flow on SauceDemo

  Scenario: Complete checkout process after adding product to cart
    Given user logs into the application with username "standard_user" and password "secret_sauce"
    When user adds the product "Sauce Labs Backpack" to their shopping cart
    And user navigates to the shopping cart page
    Then the product "Sauce Labs Backpack" should be visible in the cart
    When user proceeds to checkout
    And user enters checkout information: first name "Atrey", last name "Pote", and postal code "444705"
    And user completes the purchase
    Then a confirmation message should appear indicating successful order placement
