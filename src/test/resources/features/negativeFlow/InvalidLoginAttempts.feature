Feature: Invalid login attempts

  Background:
    Given user navigates to login page

  @Negative
  Scenario Outline: Ensure that invalid credentials prevent user from logging in
    When user populates Username field with <username> and Password field with <password>
    And user clicks the LOGIN button
    Then an error message "Invalid credentials" is shown

    Examples:
      | username  | password      |
      | wrongUser | admin123      |
      | Admin     | wrongPassword |
      | wrongUser | wrongPassword |

  @Negative
  Scenario Outline: Ensure that user cannot log in with empty username and password
    When user populates Username field with <username> and Password field with <password>
    And user clicks the LOGIN button
    Then an error message "Required" is shown

    Examples:
      | username | password |
      |          | admin123 |
      | Admin    |          |