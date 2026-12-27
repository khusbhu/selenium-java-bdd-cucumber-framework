@Cart @Regression
Feature: Shopping cart functionality

  As an authenticated user
  I want to manage products in my shopping cart
  So that I can purchase selected products

  Background:
    Given the user is on the SauceDemo login page
    When the user logs in with username "standard_user" and password "secret_sauce"
    Then the products page should be displayed

  @Smoke
  Scenario: Add a single product to the cart
    When the user adds "Sauce Labs Backpack" to the cart
    Then the cart badge count should be 1
    When the user opens the shopping cart
    Then the shopping cart page should be displayed
    And the cart should contain 1 products
    And the cart products should match the selected products

  Scenario: Add multiple products to the cart
    When the user adds the following products to the cart:
      | Sauce Labs Backpack   |
      | Sauce Labs Bike Light |
      | Sauce Labs Onesie     |
    Then the cart badge count should be 3
    When the user opens the shopping cart
    Then the cart should contain 3 products
    And the cart products should match the selected products

  Scenario: Remove a product from the cart
    When the user adds the following products to the cart:
      | Sauce Labs Backpack   |
      | Sauce Labs Bike Light |
    And the user opens the shopping cart
    And the user removes "Sauce Labs Backpack" from the cart
    Then the cart should contain 1 products
    And the cart badge count should be 1
    And the cart products should match the selected products

  Scenario: Remove all products from the cart
    When the user adds the following products to the cart:
      | Sauce Labs Backpack   |
      | Sauce Labs Bike Light |
    And the user opens the shopping cart
    And the user removes all products from the cart
    Then the shopping cart should be empty
    And the cart badge count should be 0

  Scenario: Verify empty shopping cart
    When the user opens the shopping cart
    Then the shopping cart should be empty
    And the cart badge count should be 0

  Scenario: Verify continue shopping functionality
    When the user adds "Sauce Labs Backpack" to the cart
    And the user opens the shopping cart
    And the user continues shopping
    Then the products page should be displayed
    And the cart badge count should be 1

  Scenario: Verify product quantity
    When the user adds "Sauce Labs Backpack" to the cart
    And the user opens the shopping cart
    Then the quantity of "Sauce Labs Backpack" should be 1

  Scenario: Verify shopping cart persistence
    When the user adds "Sauce Labs Backpack" to the cart
    And the user opens the shopping cart
    And the user continues shopping
    And the user adds "Sauce Labs Bike Light" to the cart
    And the user opens the shopping cart
    Then the cart should contain 2 products
    And the cart products should match the selected products

  Scenario: Remove product from the products page
    When the user adds "Sauce Labs Backpack" to the cart
    Then the cart badge count should be 1
    When the user removes "Sauce Labs Backpack" from the products page
    Then the cart badge count should be 0
    When the user opens the shopping cart
    Then the shopping cart should be empty

  Scenario: Verify checkout button availability
    When the user adds "Sauce Labs Backpack" to the cart
    And the user opens the shopping cart
    Then the checkout button should be enabled
