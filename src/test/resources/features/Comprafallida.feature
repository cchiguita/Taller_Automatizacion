Feature: fail purchase flow
  As a user of the SauceDemo website,
  I want to be able to make a fail purchase.
  To validate that the purchase flow works correctly.

  Background:
    Given the user accesses the website

  @testFail
  Scenario Outline: fail purchase of products
    When The user logs in using the data from Excel.
    And go to shopping cart
    And proceed to checkout
    And complete the purchase form
    Then validates the message "<confirmation_message>"
    Examples:
      | confirmation_message |
      | Thank you for your order! BUG  |