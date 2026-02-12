Feature: Cart Module Validation

  Background:
    Given User launches Flipkart application
    And User closes login popup
    And User searches for "iphone"
    And User selects the first product
    And User switches to product window

  Scenario: Add product to cart
    When User clicks on Add to Cart button
    Then User should be navigated to Cart page

  Scenario: Verify product added successfully
    When User clicks on Add to Cart button
    Then Product should be added successfully

  Scenario: Verify cart item count is updated
    When User clicks on Add to Cart button
    Then Cart item count should be updated

  Scenario: Increase product quantity
    Given Product is already added to cart
    When User increases the product quantity
    Then Product quantity should be increased

  Scenario: Decrease product quantity
    Given Product is already added to cart
    When User decreases the product quantity
    Then Product quantity should be decreased

  Scenario: Remove product from cart
    Given Product is already added to cart
    When User removes the product from cart
    Then Product should be removed successfully

  Scenario: Verify empty cart message
    Given Cart is empty
    Then Empty cart message should be displayed