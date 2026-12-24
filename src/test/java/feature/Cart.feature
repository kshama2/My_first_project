Feature: Shopping Cart Management

  Background:
    Given I launch the browser and navigate to "https://www.automationexercise.com/"
    And I am logged in with valid credentials

  @TC_005 @Smoke
  Scenario: Add a product to cart and verify it
    When I navigate to the Products page
    And I click Add to cart on the first product
    And I click View Cart on the confirmation popup
    Then the added product should be present in the cart section

  @TC_006
  Scenario: Remove a product from the cart
    Given I have a product added in the cart
    When I open the Cart page
    And I delete the first product from the cart list
    Then the deleted product should be removed from the cart

  @TC_007
  Scenario: Increase product quantity before adding to cart
    When I navigate to the Products page
    And I click View Product on the first product
    And I set the quantity to "4"
    And I click Add to cart and open View Cart
    Then the product should be visible in the cart with quantity "4"

  @TC_009
  Scenario: Add multiple products to cart and verify count
    When I navigate to the Products page
    And I add 4 different products to the cart using Continue Shopping
    And I open the Cart page
    Then all 4 added products should be visible in the cart