Feature: NPA Login and Log-off functionality
  Scenario Outline: NPA Successful Login and Log-Off
    Given NPA User is on the login page
    And User clicks on login button
    When User enters valid "<usernamepassword>"
    Then User "<usernamepassword>" should logged in successfully
    When User click on log-off button
    Then User should be logged out
#    And User should close the browser

    Examples:
    |     usernamepassword     |
    |  NPX:a000                |