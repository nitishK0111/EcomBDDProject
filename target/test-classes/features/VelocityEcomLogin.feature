Feature: Velocity Ecom Login

#  Scenario: user login as an Admin
 #  Given user is on ecom login page
#    When user clicks on admin button
#    And user enters userName as "9923478751"
#    And user enters password as "Velocity@123"
#    And user clicks on access dashboard
#    Then user navigates to dashboard page
#
#  Scenario:  user login as customer
#    Given user is on ecom login page
#    When  user clicks on customer button
#    When  user enters userName as "8888888888"
#    And   user enters password as "Velocity@789"
#    And user clicks on access products
#    Then user navigates to product list

#  Scenario Outline: login with multiple Admin users
#    Given user is on ecom login page
#    When user clicks on admin button
#    And  user enters userName as "<username>"
#    And user enters password as "<password>"
#    And  user clicks on access dashboard
#    Then user navigates to dashboard page
#    Examples:
#      | username   | password |
#      | 1111111111 | Test@1   |
#      | 2222222222 | Test@2   |
#      | 3333333333 | Test@3   |

  Scenario: Sign up users
    Given user is on signup page
    When user enters registration details and clicks sign up button
      | FirstName | LastName | Email          |
      | John      | Doe      | john@test.com  |
      | Sam       | Smith    | sam@test.com   |
      | Rohit     | Sharma   | Rohit@test.com |
    Then user registration should successful done



