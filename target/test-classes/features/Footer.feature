Feature: Footer Module Validation

  Scenario: Verify footer section is displayed
    Given user launches Flipkart
    When user scrolls to footer
    Then footer section should be displayed

  Scenario: Verify footer links are displayed
    Given user launches Flipkart
    When user scrolls to footer
    Then footer links should be displayed