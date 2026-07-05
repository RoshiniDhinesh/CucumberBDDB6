Feature: Login page automation of Sauce Demo Application
  Scenario Outline: check login is successful with valid credentials
    Given user is on login page
    When user enters valid "<username>" and "<password>"
    And clicks on login button
    Then user should be navigated to the home page
    And close the browser
    Examples:
      | username      | password     |
      | standard_user | secret_sauce |


