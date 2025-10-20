Feature: Favebook Application

  Scenario Outline: Test facebook login Functionality
    Given user is on login page
    When user enter uname as "<username>"
    And user enter pass as "<password>"
    And user click on login button
    Then user validate currentUrl of login page

    Examples:
      | username | password |
      | jeet     | Jeet@123 |
