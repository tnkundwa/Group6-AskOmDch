@category
Feature: Browse By Category

  Scenario Outline: Browse by categories
    Given I'm on the Store Page
    When  input the category <category>
    Then I should see the products in the category <category> only

    Examples:
      | category           |
      | Men’s Shoes  (1)   |
      | Women’s Shoes  (1) |
      | Men’s Shirts  (1)  |