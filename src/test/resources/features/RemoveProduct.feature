Feature: Remove From Cart


  Scenario: Removing a product from Cart
    Given the customer has at least one product in the cart
    And is on the cart page
    When the customer deletes one of the products from the cart
    Then the product should be removed from the cart
    And a confirmation text should be displayed
    And an undo link should be displayed