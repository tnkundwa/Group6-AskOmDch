Feature: Checkout as a Guest

  Scenario: Checking out as a returning guest
    Given the customer has at least one product in the cart
    And I'm on the Checkout page
    And I then I choose to login as a return customer
    And I use login in with valid credentials
      | Username  | password |
      | dorine_08 | 123      |
    And I place an order
    Then the order should be placed successfully