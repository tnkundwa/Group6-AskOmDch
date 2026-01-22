Feature: View Cart
  As a customer
  I want to view my shopping cart
  So that I can confirm the items before checkout

  Background:
    Given the application is up and running
    And I have added the following products to the cart
      | product          |
      | Basic Blue Jeans |
      | Denim Blue Jeans |
      | Blue Tshirt      |

  Scenario: Customer views the cart by clicking the cart icon
    When I click on the cart icon
    Then I should be redirected to the cart page

  Scenario: Customer hovers over the cart icon to view mini cart
    When I hover over the cart icon
    Then I should see the mini cart dropdown displayed

