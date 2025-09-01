Feature: Login as admin

  @Positive
  Scenario: Verify that user can login with valid credentials
    Given user navigates to login page
    When user populates login field with valid credentials
    And user clicks the LOGIN button
    Then user is redirected to dashboard page
