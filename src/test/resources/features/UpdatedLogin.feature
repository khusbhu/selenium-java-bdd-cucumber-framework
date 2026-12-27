@Login @Regression
Feature: Login functionality

  As a registered user
  I want to log in to the application
  So that I can access the products page

  Background:
    Given the user is on the SauceDemo login page

  @Smoke @Positive
  Scenario: Verify successful login with valid credentials
    When the user logs in with username "standard_user" and password "secret_sauce"
    Then the products page should be displayed

  @Negative
  Scenario Outline: Verify login failure for <testCase>
    When the user logs in with username "<username>" and password "<password>"
    Then the login error "<error>" should be displayed

    Examples:
      | testCase          | username        | password       | error                                                                     |
      | Invalid password  | standard_user   | wrong_password | Epic sadface: Username and password do not match any user in this service |
      | Locked out user   | locked_out_user | secret_sauce   | Epic sadface: Sorry, this user has been locked out.                       |
      | Invalid username  | invalid_user    | secret_sauce   | Epic sadface: Username and password do not match any user in this service |
      | Empty username    |                 | secret_sauce   | Epic sadface: Username is required                                        |
      | Empty password    | standard_user   |                | Epic sadface: Password is required                                        |
      | Empty credentials |                 |                | Epic sadface: Username is required                                        |

  @DataTable @Positive
  Scenario: Verify login using DataTable credentials
    When the user logs in using the following credentials
      | username | standard_user |
      | password | secret_sauce  |
    Then the products page should be displayed

  @Context
  Scenario: Verify scenario context data sharing
    When the user logs in with username "standard_user" and password "secret_sauce"
    Then the products page should be displayed
    When the user remembers the first product name
    Then the remembered product name should be "Sauce Labs Backpack"