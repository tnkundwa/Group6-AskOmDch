Feature:

  Scenario: Undo removing product from cart
    Given the user has at least one product in the cart
    And is on the cart page
    And the user deletes one of the products from the cart
    When the user clicks on the undo link
    Then the product should be back in the cart
