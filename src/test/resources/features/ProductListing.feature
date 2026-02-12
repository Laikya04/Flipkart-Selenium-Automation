Feature: Product Listing Module

  Scenario: Verify product listing page displays multiple products
    Given user launches Flipkart
    When user searches for product "laptop"
    Then multiple products should be displayed

  Scenario: Apply price filter and verify filtered results
    Given user launches Flipkart
    When user searches for product "laptop"
    And user applies price filter
    Then products should be filtered by price

  Scenario: Apply brand filter and verify filtered results
    Given user launches Flipkart
    When user searches for product "laptop"
    And user applies brand filter
    Then products should be filtered by brand

  Scenario: Clear applied filters and verify results reset
    Given user launches Flipkart
    When user searches for product "laptop"
    And user applies price filter
    And user applies brand filter
    And user clears all filters
    Then product results should be reset

  Scenario: Verify product count changes after applying filters
    Given user launches Flipkart
    When user searches for product "laptop"
    And user applies brand filter
    Then product count should change