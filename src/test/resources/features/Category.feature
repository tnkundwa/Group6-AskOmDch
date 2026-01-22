@category
Feature: category filter
  As a customer
  I want to filter the products by category
  So that I can find the products I am looking for

  Scenario Outline: filter by categories
    Given I'm on the Store Page
    When  input the category <category>
    Then I should see the products in the category <category> only

    Examples:
      | category |
      |Men’s Shoes  (1)|
      |Women’s Shoes  (1)|
      |Men’s Shirts  (1)    |