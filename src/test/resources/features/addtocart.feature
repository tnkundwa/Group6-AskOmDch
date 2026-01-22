Feature: View Cart
  As a customer
  I want to view my shopping cart
  So that I can confirm the items before checkout

  Background:
    Given the application is up and running
    And I have added the following products to the cart:
      | product   |
      | "Laptop"  |
      | "Headset" |

  Scenario: Customer views the cart by clicking the cart icon
    When I click on the cart icon
    Then I should see 1 "Laptop" in the cart
    And I should see 2 "Headset" in the cart
    And I should be redirected to the cart page