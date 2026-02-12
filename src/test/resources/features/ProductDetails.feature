Feature: Product Details Module

  Scenario: Click on a product and navigate to product details page
    Given user launches Flipkart
    When user searches for product "iPhone"
    And user clicks on a product
    Then product details page should be displayed

  Scenario: Verify product title is displayed
    Given user launches Flipkart
    When user searches for product "iPhone"
    And user clicks on a product
    Then product title should be displayed

  Scenario: Verify product price is displayed
    Given user launches Flipkart
    When user searches for product "iPhone"
    And user clicks on a product
    Then product price should be displayed

  Scenario: Verify product images are displayed
    Given user launches Flipkart
    When user searches for product "iPhone"
    And user clicks on a product
    Then product images should be displayed

  Scenario: Verify product description section is visible
    Given user launches Flipkart
    When user searches for product "iPhone"
    And user clicks on a product
    Then product description section should be visible