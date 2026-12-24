Feature: Product Catalog, Search, and Reviews

  Background:
    Given I launch the browser and navigate to "https://www.automationexercise.com/"

  @TC_003
  Scenario: Verify that category filters work correctly
    When I expand the "Men" category on the left sidebar
    And I click on the "Tshirts" sub-category
    Then the category URL and heading should match "MEN - TSHIRTS PRODUCTS"

  @TC_004
  Scenario: Verify that product search works correctly
    Given I am logged in with valid credentials
    When I navigate to the Products page
    And I copy the first product name and enter it into the search bar
    And I click the Search button
    Then only the searched product should be visible under "SEARCHED PRODUCTS"

  @TC_008
  Scenario: Write and submit a product review
    Given I am logged in with valid credentials
    When I navigate to the Products page
    And I click View Product on the first product
    And I scroll down to the Write Your Review section
    And I enter reviewer name "Amit", email "amit@mail.com", and review text "Great quality product!"
    And I click the Submit review button
    Then the "Thank you for your review." confirmation message should appear