@search
Feature: Search for Products
  As a customer
  I want to search for products
  So that I can find the product I want

  Scenario Outline: Search for a Product that are in Store
    Given I'm on the Store Page
    When I enter <productName> in the search field
    And I click on the search button
    Then I should see only  <productName> on the storePage

    Examples:
      | productName |
      | blue        |
      | BLUE JEANS  |

  @invalidProducts
  Scenario Outline: Search for a Product that are not in Store
    Given I'm on the Store Page
    When I enter <productName> in the search field
    And I click on the search button
    Then I should see only  <productName> on the storePage

    Examples:
      | productName |
      | guns        |
      | watches     |
