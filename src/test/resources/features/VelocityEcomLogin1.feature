Feature: Login to Velocity Ecom

  Background:
    Given user is on ecom login page
@regression
  Scenario: user login as an Admin
    When user clicks on admin button
    And user enters userName as "9923478751"
    And user enters password as "Velocity@123"
    And user clicks on access dashboard
    Then user navigates to dashboard page
@functional
  Scenario:  user login as customer
    When  user clicks on customer button
    When  user enters userName as "8888888888"
    And   user enters password as "Velocity@789"
    And user clicks on access products
    Then user navigates to product list