Feature: Flipkart Home Page Module

  Scenario: Verify Flipkart home page loads successfully
    Given user launches Flipkart
    Then home page should load successfully

  Scenario: Verify login popup is displayed on page load
    Given user launches Flipkart
    Then login popup behavior should be verified

  Scenario: Close login popup and verify user remains on home page
    Given user launches Flipkart
    When user closes login popup
    Then user should remain on home page

  Scenario: Verify presence of search box on home page
    Given user launches Flipkart
    When user closes login popup
    Then search box should be displayed

  Scenario: Verify presence of category menu items
    Given user launches Flipkart
    When user closes login popup
    Then category menu items should be displayed

  Scenario: Verify presence of banners and promotional sections
    Given user launches Flipkart
    When user closes login popup
    Then banners and promotional sections should be displayed