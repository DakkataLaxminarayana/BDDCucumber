Feature: Login function

  @login
  Scenario: check login with valid credential
    Given user is on login page
    When user enter username and password
    And clicks on login button
    Then user navigated to home page
