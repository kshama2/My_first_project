Feature: End-to-End Checkout and Order Placement

  Background:
    Given I launch the browser and navigate to "https://www.automationexercise.com/"
    And I am logged in with valid credentials

  @TC_010 @E2E
  Scenario: Complete checkout and place an order
    When I navigate to the Products page
    And I add a product to the cart and open View Cart
    And I click Proceed To Checkout
    And I click Place Order
    And I enter card details with name "amit kumar", card number "789456123012", CVC "342", month "12", and year "2028"
    And I click Pay and Confirm Order
    Then the "ORDER PLACED!" confirmation message should be displayed