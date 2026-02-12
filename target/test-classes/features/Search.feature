Feature: Flipkart Search Module

  Scenario: Search for a product using valid keyword
    Given user launches Flipkart
    When user searches for product "iphone"
    Then search should be performed successfully

  Scenario: Search for a product using invalid keyword
    Given user launches Flipkart
    When user searches for product "abcdxyz123"
    Then search should be performed successfully

  Scenario: Search for a product using special characters
    Given user launches Flipkart
    When user searches for product "@@@###"
    Then search should be performed successfully

  Scenario: Verify search results page is displayed
    Given user launches Flipkart
    When user searches for product "laptop"
    Then search results page should be displayed

  Scenario: Verify products are listed based on search keyword
    Given user launches Flipkart
    When user searches for product "laptop"
    Then products should be displayed for the search