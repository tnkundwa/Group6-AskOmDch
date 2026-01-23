Feature: Filter by Price
  As a customer
  I want to be able to adjust the price and get the products within that price range
  So that I can easily find the products I want

  Scenario Outline: Filtering products by price
    Given I'm on the Store Page
    When I adjust the price slider by <startingPrice> <endPrice>
    Then only the products within the price range are displayed

    Examples:
      | startingPrice | endPrice |
      | 40            | 100      |
      | 30            | 120      |