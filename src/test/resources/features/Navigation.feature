Feature: Navigation Module Validation

  Background:
    Given User launches Flipkart application
    And User closes login popup

  Scenario: Navigate to a category from home page
    When User clicks on "Mobiles" category

  Scenario: Verify category page is displayed
    Given User clicks on "Mobiles" category
    Then Category page should be displayed

  Scenario: Navigate back to home page using logo
    Given User clicks on "Mobiles" category
    When User clicks on Flipkart logo

  Scenario: Verify navigation between pages works correctly
    Given User clicks on "Mobiles" category
    And User clicks on Flipkart logo
    Then Home page should be displayed