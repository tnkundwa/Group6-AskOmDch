Feature: Creating an Account

  Scenario: Creating an account using valid credentials
    Given I'm at the Accounts Page
    When I sign up with valid credentials
      | Username  | email              | password  |
      | t_nkundwa00 | tnkundwa00@gmail.com | t_nkundwa00 |
    Then I should be taken to the accounts page of my personal account
    And I should receive a successful message