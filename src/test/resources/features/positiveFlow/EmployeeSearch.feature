Feature: Employee search

  Background:
    Given user logs in as Admin
    And user navigates to PIM page

  Scenario Outline: Search employee by field
    When user enters <value> in <field> field
    And user clicks the SEARCH button
    Then search results should only display employees where <field> is <value>

    Examples:
      | field           | value        |
      | Employee Name   | John         |
      | Employee Id     | 0371         |
      | Supervisor Name | joker selvam |

  Scenario Outline: Search employees by dropdown filters
    When user selects <option> from <dropdown> dropdown
    And user clicks the SEARCH button
    Then search results should only display employees where <dropdown> is <option>

    Examples:
      | dropdown          | option                     |
      | Employment Status | Full-Time Permanent        |
      | Job Title         | QA Engineer                |
      | Sub Unit          | Quality Assurance          |
      | Include           | Current and Past Employees |

  Scenario: Verify Reset button clears all filters
    When user completes Employee Information form with following data:
      | Employee Name     | Charles Carter             |
      | Employee Id       | 12345                      |
      | Supervisor Name   | Jane Beck                  |
      | Employment Status | Part-Time Contract         |
      | Job Title         | QA Engineer                |
      | Sub Unit          | Quality Assurance          |
      | Include           | Current and Past Employees |
    And user clicks the RESET button
    Then all filters should be cleared



