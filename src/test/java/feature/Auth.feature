  Feature: User Authentication and Registration on Automation Exercise

  Background:
    Given I launch the browser and navigate to "https://www.automationexercise.com/"

  @TC_AUTH_01 @Smoke
  Scenario: Create a successful new user in the system

    Given I launch the browser and navigate to "https://www.automationexercise.com/"
    When I click on the Signup / Login link
    And I sign up with name "Amit Kumar" and unique email
    And I fill registration details with password "Test@123", first name "Amit", last name "Kumar", address "MG Road", state "Maharashtra", city "Pune", zip "411001", and mobile "9876543210"
    Then the account created page should be displayed with URL containing "/account_created"




  @TC_Login_02 @Smoke
  Scenario: Existing user with valid details should be able to login
    When I click on the Signup / Login link
    And I enter valid email "amit@email.com" and password "Test@123"
    And I click the Login button
    Then the user dashboard should open showing Logged in user
    //added