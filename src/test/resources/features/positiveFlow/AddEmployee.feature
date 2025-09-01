Feature: Add employee

  @Positive
  Scenario: Add employee with required information
    Given user logs in as Admin
    When user navigates to PIM page
    And user selects Add Employee section
    And user populates fields with following data:
      | First Name | Last Name | Employee Id |
      | John       | Doe       | random      |
    And user clicks the SAVE button
    Then a success notification is shown