Feature: Ecom Login
  @regression
  Scenario: Verify  valid Login
    Given  user is on login page
    When  user enters username
    And user enters password
    And  user clicks on login button
    Then  user should navigate to dashborad

  @functional
  Scenario: Verify invalid login
    Given user is on login page
    When user enters invalid username
    When user enters invalid password
    And  user clicks on login button
    Then user should see error msg

Scenario: test
  Given user is on ecom login page