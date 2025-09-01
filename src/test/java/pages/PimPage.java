package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class PimPage extends BasePage {

    private final Locator ADD_EMPLOYEE = page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Add Employee"));

    public void selectAddEmployeeSection() {
        click(ADD_EMPLOYEE);
    }
}
