Feature: Add Product to Cart
  As a customer
  I want to be able to add any product of my choice to the cart
  So that I can purchase it.

  @end-to-end
  Scenario Outline:Add one Quantity to the Cart
    Given I'm on the "<pageName>" Page
    When I add a "<product_name>" to the cart
    Then I should see 1 "<product_name>" in the cart
    Examples:
      | pageName | product_name    |
      | Store    | Blue Shoes      |
      | Women    | Anchor Bracelet |
      | Men      | Blue Shoes      |

#    Scenario: Add one quantity from Store
#      Given I'm on the Store Page
#      When I add a "Blue Shoes" to the cart
#      Then I should see 1 "Blue Shoes" in the cart