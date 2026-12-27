
@Products @Regression
Feature: Products page functionality

  As an authenticated user
  I want to view and sort products
  So that I can select products for purchase

  Background:
    Given the user is on the SauceDemo login page
    When the user logs in with username "standard_user" and password "secret_sauce"
    Then the products page should be displayed

  @Smoke
  Scenario: Verify total product count
    Then 6 products should be displayed

  Scenario: Verify all available product names
    Then the following products should be displayed:
      | Sauce Labs Backpack               |
      | Sauce Labs Bike Light             |
      | Sauce Labs Bolt T-Shirt           |
      | Sauce Labs Fleece Jacket          |
      | Sauce Labs Onesie                 |
      | Test.allTheThings() T-Shirt (Red) |

  @ProductPrice
  Scenario Outline: Verify individual product prices
    Then the price of "<product>" should be "<price>"

    Examples:
      | product                           | price |
      | Sauce Labs Backpack               | 29.99 |
      | Sauce Labs Bike Light             | 9.99  |
      | Sauce Labs Bolt T-Shirt           | 15.99 |
      | Sauce Labs Fleece Jacket          | 49.99 |
      | Sauce Labs Onesie                 | 7.99  |
      | Test.allTheThings() T-Shirt (Red) | 15.99 |

  @Sorting
  Scenario Outline: Verify sorting products by name
    When the user sorts products by "<sortOption>"
    Then product names should be sorted in "<order>" order

    Examples:
      | sortOption    | order      |
      | Name (A to Z) | ascending  |
      | Name (Z to A) | descending |

  @Sorting
  Scenario Outline: Verify sorting products by price
    When the user sorts products by "<sortOption>"
    Then product prices should be sorted in "<order>" order

    Examples:
      | sortOption           | order      |
      | Price (low to high)  | ascending  |
      | Price (high to low)  | descending |
