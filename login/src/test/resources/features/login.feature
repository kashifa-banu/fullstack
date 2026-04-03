Feature: Myntra login feature

  @smoke
  Scenario: Login with invalid password
    Given user launch myntra site
    When clicked on login
    Then Login screen displays