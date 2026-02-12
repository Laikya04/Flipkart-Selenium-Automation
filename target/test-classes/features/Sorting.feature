Feature: Product Sorting Module

  Scenario: Sort products by Price Low to High
    Given user launches Flipkart
    When user searches for product "laptop"
    And user sorts products by price low to high
    Then products should be sorted in ascending order

  Scenario: Sort products by Price High to Low
    Given user launches Flipkart
    When user searches for product "laptop"
    And user sorts products by price high to low
    Then products should be sorted in descending order

  Scenario: Sort products by Popularity
    Given user launches Flipkart
    When user searches for product "laptop"
    And user sorts products by popularity
    Then products should be sorted by popularity

  Scenario: Verify sorting reflects correctly in product list
    Given user launches Flipkart
    When user searches for product "laptop"
    And user sorts products by price low to high
    Then product list should refresh after sorting