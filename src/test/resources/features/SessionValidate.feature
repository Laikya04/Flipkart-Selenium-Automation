Feature: Session Validation Module

  Scenario: Verify session remains active after page refresh
    Given user launches Flipkart
    When user refreshes the page
    Then session should remain active

  Scenario: Verify session remains active after navigation
    Given user launches Flipkart
    When user navigates back
    Then session should remain active