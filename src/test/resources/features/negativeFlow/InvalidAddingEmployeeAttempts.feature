Feature: Invalid adding employee attempts

  Scenario Outline: Ensure that a user cannot add an employee with mandatory fields empty
    Given user logs in as Admin
    When user navigates to PIM page
    And user selects Add Employee section
    And user populates fields with following data:
      | First Name  | Last Name  | Employee Id  |
      | <firstName> | <lastName> | <employeeId> |
    And user clicks the SAVE button
    Then an error message "Required" is shown

    Examples:
      | firstName | lastName | employeeId |
      | John      | Doe      |            |
      | John      |          | random     |
      |           | Doe      | random     |