package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import enums.EmployeeField;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class EmployeeListPage extends BasePage {

    private final Locator EMPLOYEE_NAME_FIELD = page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Type for hints...")).first();
    private final Locator EMPLOYEE_ID_FIELD = page.getByRole(AriaRole.TEXTBOX).nth(2);
    private final Locator SUPERVISOR_NAME_FIELD = page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Type for hints...")).nth(1);
    private final Locator SEARCH_BUTTON = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Search"));
    private final Locator FIRST_NAME_COLUMN = page.getByRole(AriaRole.CELL, new Page.GetByRoleOptions().setName("John").setExact(true)).first();
    private final Locator ID_COLUMN = page.getByRole(AriaRole.CELL, new Page.GetByRoleOptions().setName("0371"));
    private final Locator SUPERVISOR_COLUMN = page.getByRole(AriaRole.CELL, new Page.GetByRoleOptions().setName("joker selvam"));
    private final Locator EMPLOYMENT_STATUS_DROPDOWN = page.locator("form i").first();
    private final Locator INCLUDE_DROPDOWN = page.locator("form i").nth(1);
    private final Locator JOB_TITLE_DROPDOWN = page.locator("form i").nth(2);
    private final Locator SUB_UNIT_DROPDOWN = page.locator("form i").nth(3);
    private final Locator RESET_BUTTON = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Reset"));

    public void clickSearchButton() {
        click(SEARCH_BUTTON);
    }

    public void verifyResponse(EmployeeField field, String expectedValue) {
        String actualValue = switch (field) {
            case EMPLOYEE_NAME -> FIRST_NAME_COLUMN.innerText().trim();
            case EMPLOYEE_ID -> ID_COLUMN.innerText().trim();
            case SUPERVISOR_NAME -> SUPERVISOR_COLUMN.innerText().trim();
            case EMPLOYMENT_STATUS -> page.getByText("Full-Time Permanent").innerText().trim();
            case JOB_TITLE -> page.getByText("QA Engineer").innerText().trim();
            case SUB_UNIT -> page.getByText("Quality Assurance").innerText().trim();
            case INCLUDE -> page.getByText("Current and Past Employees").innerText().trim();
        };

        assertEquals(expectedValue, actualValue,
                "Expected value '" + expectedValue + "' not found for field '" + field.getDisplayName() + "'");
    }

    public void clickResetButton() {
        click(RESET_BUTTON);
    }

    public void verifyIfFiltersAreCleared() {
        String empName = page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Type for hints...")).first().inputValue();
        assertTrue(empName.isEmpty(), "Employee Name field not cleared!");

        String empId = page.getByRole(AriaRole.TEXTBOX).nth(2).inputValue();
        assertTrue(empId.isEmpty(), "Employee Id field not cleared!");

        String supervisor = page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Type for hints...")).nth(1).inputValue();
        assertTrue(supervisor.isEmpty(), "Supervisor Name field not cleared!");

        String empStatus = page.getByText("-- Select --").first()
                .innerText();
        assertEquals("-- Select --", empStatus, "Employment Status not reset!");

        String jobTitle = page.getByText("-- Select --").nth(1)
                .innerText();
        assertEquals("-- Select --", jobTitle, "Job Title not reset!");

        String subUnit = page.getByText("-- Select --").nth(2)
                .innerText();
        assertEquals("-- Select --", subUnit, "Sub Unit not reset!");

        String include = page.getByText("Current Employees Only")
                .innerText();
        assertEquals("Current Employees Only", include, "Include not reset!");
    }

    public void populateField(EmployeeField field, String value) {
        Locator selectedOption = page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName(value));

        switch (field) {
            case EMPLOYEE_NAME -> fill(EMPLOYEE_NAME_FIELD, value);
            case EMPLOYEE_ID -> fill(EMPLOYEE_ID_FIELD, value);
            case SUPERVISOR_NAME -> fill(SUPERVISOR_NAME_FIELD, value);

            case EMPLOYMENT_STATUS -> {
                click(EMPLOYMENT_STATUS_DROPDOWN);
                click(selectedOption);
            }
            case JOB_TITLE -> {
                click(JOB_TITLE_DROPDOWN);
                click(selectedOption);
            }
            case SUB_UNIT -> {
                click(SUB_UNIT_DROPDOWN);
                click(selectedOption);
            }
            case INCLUDE -> {
                click(INCLUDE_DROPDOWN);
                click(selectedOption);
            }
        }
    }
}


