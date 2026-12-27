
@Checkout @Regression
Feature: Checkout and order completion

  As an authenticated customer
  I want to purchase selected products
  So that I can successfully complete my order

  Background:
    Given the user is on the SauceDemo login page
    When the user logs in with username "standard_user" and password "secret_sauce"
    Then the products page should be displayed
    When the user adds the following products to the cart:
      | Sauce Labs Backpack   |
      | Sauce Labs Bike Light |
    Then the cart badge count should be 2
    When the user opens the shopping cart
    Then the cart should contain 2 products
    And the cart products should match the selected products
    When the user proceeds to checkout
    Then the checkout information page should be displayed

  Scenario: Checkout with valid customer information
    When the user enters first name "Test", last name "Customer" and postal code "500001"
    And the user continues to checkout overview
    Then the checkout overview page should be displayed

  @Negative
  Scenario Outline: Validate mandatory checkout fields
    When the user enters first name "<firstName>", last name "<lastName>" and postal code "<postalCode>"
    And the user continues to checkout overview
    Then the checkout error message should be "<errorMessage>"
    And the checkout information page should be displayed

    Examples:
      | firstName | lastName | postalCode | errorMessage                   |
      |           | Customer | 500001     | Error: First Name is required  |
      | Test      |          | 500001     | Error: Last Name is required   |
      | Test      | Customer |            | Error: Postal Code is required |
      |           |          |            | Error: First Name is required  |

  Scenario: Verify checkout overview products and quantities
    When the user enters first name "Test", last name "Customer" and postal code "500001"
    And the user continues to checkout overview
    Then the checkout overview page should be displayed
    And the order products should match the selected products
    And all order product quantities should be 1
    And payment and shipping information should be displayed

  Scenario: Verify checkout order summary calculations
    When the user enters first name "Test", last name "Customer" and postal code "500001"
    And the user continues to checkout overview
    Then the checkout overview page should be displayed
    And the order subtotal should be correct
    And the order tax should be correct
    And the order total should be correct

  Scenario: Cancel checkout information
    When the user cancels checkout information
    Then the shopping cart page should be displayed
    And the cart should contain 2 products
    And the cart products should match the selected products

  Scenario: Cancel checkout overview
    When the user enters first name "Test", last name "Customer" and postal code "500001"
    And the user continues to checkout overview
    Then the checkout overview page should be displayed
    When the user cancels checkout overview
    Then the products page should be displayed
    And the cart badge count should be 2

  @Smoke @E2E
  Scenario: Complete end-to-end purchase successfully
    When the user enters first name "Test", last name "Customer" and postal code "500001"
    And the user continues to checkout overview
    Then the checkout overview page should be displayed
    And the order products should match the selected products
    And all order product quantities should be 1
    And the order subtotal should be correct
    And the order tax should be correct
    And the order total should be correct
    When the user finishes the order
    Then the checkout complete page should be displayed
    And the order confirmation message should be "Thank you for your order!"
    When the user returns to the products page
    Then the products page should be displayed
    And the cart badge count should be 0
