@login
Feature: Login access baseline
  As a FoodTech operator
  I want to sign in with my assigned credentials
  So that I can enter the main application securely

  Scenario: Operator enters the main application with valid credentials
    Given the FoodTech access screen is available
    And a FoodTech operator is on the access screen
    When the operator signs in with valid access credentials
    Then the operator is admitted to the main application

  Scenario: Person is denied access with rejected credentials
    Given the FoodTech access screen is available
    And a person is on the access screen
    When the person signs in with rejected access credentials
    Then access is denied with a visible invalid credentials message
