Feature: successful purchase flow
  As a user of the SauceDemo website,
  I want to be able to make a successful purchase.
  To validate that the purchase flow works correctly.

  Background:
    Given the user accesses the website

    @testsuccessful
    Scenario Outline: Successful purchase of products
      When The user logs in using the data from Excel.
      And add "<quantity_products>" to cart
      And go to shopping cart
      And proceed to checkout
      And complete the purchase form
      And confirm the order
      Then validates the message "<confirmation_message>"
      Examples:
        | quantity_products | confirmation_message      |
        | 3                 | Thank you for your order! |