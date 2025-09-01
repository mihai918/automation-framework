package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import config.PropertyReader;
import helpers.NumberGenerator;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class AddEmployeePage extends BasePage {

    private final String ADD_EMPLOYEE_URL = PropertyReader.getProperty("app.url") + PropertyReader.getProperty("add.employee.endpoint");
    private final Locator FIRST_NAME_FIELD = page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("First Name"));
    private final Locator LAST_NAME_FIELD = page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Last Name"));
    private final Locator EMPLOYEE_ID_FIELD = page.getByRole(AriaRole.TEXTBOX).nth(4);
    private final Locator SAVE_BUTTON = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Save"));
    private final Locator SUCCESS_NOTIFICATION = page.getByText("Successfully Saved");
    private final Locator REQUIRED_ERROR = page.getByText("Required", new Page.GetByTextOptions().setExact(true));

    public boolean isOnPage() {
        return page.url().equals(ADD_EMPLOYEE_URL);
    }

    public void populateFirstName(String firstName) {
        if (firstName == null) firstName = " ";
        fill(FIRST_NAME_FIELD,firstName);
    }

    public void populateLastName(String lastName) {
        if (lastName == null) lastName = " ";
        fill(LAST_NAME_FIELD,lastName);
    }

    public int populateRandomEmployeeId() {
        int randomNumber = NumberGenerator.generateEmployeeId();
        fill(EMPLOYEE_ID_FIELD, String.valueOf(randomNumber));

        return randomNumber;
    }

    public void populateEmployeeId(String employeeId) {
        if (employeeId == null) employeeId = " ";
        fill(EMPLOYEE_ID_FIELD, employeeId);
    }

    public void clickSaveButton() {
        click(SAVE_BUTTON);
    }

    public void assertEmployeeIsAdded() {
        assertThat(SUCCESS_NOTIFICATION).isVisible();
    }

    public void assertErrorIsDisplayed() {
        assertThat(REQUIRED_ERROR).isVisible();
    }
}
