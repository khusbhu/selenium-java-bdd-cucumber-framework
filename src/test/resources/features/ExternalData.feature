@ExternalData @Regression
Feature: Checkout using external test data

  As an automation engineer
  I want to retrieve customer data from external files
  So that test data can be maintained independently

  Background:
    Given the user is on the SauceDemo login page
    When the user logs in with username "standard_user" and password "secret_sauce"
    Then the products page should be displayed
    When the user adds "Sauce Labs Backpack" to the cart
    Then the cart badge count should be 1
    When the user opens the shopping cart
    Then the cart should contain 1 products
    When the user proceeds to checkout
    Then the checkout information page should be displayed

  @JSON
  Scenario Outline: Checkout using JSON customer data
    When the user enters customer information for "<dataKey>" from "JSON"
    And the user continues to checkout overview
    Then the checkout overview page should be displayed
    And the order products should match the selected products
    And the order total should be correct

    Examples:
      | dataKey        |
      | validCustomer  |
      | secondCustomer |

  @Excel
  Scenario Outline: Checkout using Excel customer data
    When the user enters customer information for "<dataKey>" from "Excel"
    And the user continues to checkout overview
    Then the checkout overview page should be displayed
    And the order products should match the selected products
    And the order total should be correct

    Examples:
      | dataKey        |
      | validCustomer  |
      | secondCustomer |

  @CSV
  Scenario Outline: Checkout using CSV customer data
    When the user enters customer information for "<dataKey>" from "CSV"
    And the user continues to checkout overview
    Then the checkout overview page should be displayed
    And the order products should match the selected products
    And the order total should be correct

    Examples:
      | dataKey        |
      | validCustomer  |
      | secondCustomer |

  @Negative @JSON
  Scenario Outline: Validate mandatory fields using external JSON data
    When the user enters customer information for "<dataKey>" from "JSON"
    And the user continues to checkout overview
    Then the checkout error message should be "<errorMessage>"
    And the checkout information page should be displayed

    Examples:
      | dataKey           | errorMessage                   |
      | missingFirstName  | Error: First Name is required  |
      | missingLastName   | Error: Last Name is required   |
      | missingPostalCode | Error: Postal Code is required |
      | emptyCustomer     | Error: First Name is required  |

  @Negative @Excel
  Scenario: Validate missing postal code using Excel
    When the user enters customer information for "missingPostalCode" from "Excel"
    And the user continues to checkout overview
    Then the checkout error message should be "Error: Postal Code is required"
    And the checkout information page should be displayed

  @Negative @CSV
  Scenario: Validate missing first name using CSV
    When the user enters customer information for "missingFirstName" from "CSV"
    And the user continues to checkout overview
    Then the checkout error message should be "Error: First Name is required"
    And the checkout information page should be displayed

  @Smoke @E2E @JSON
  Scenario: Complete purchase using external customer data
    When the user enters customer information for "validCustomer" from "JSON"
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
