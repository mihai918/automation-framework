package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class SidePanel extends BasePage {

    private final Locator PIM_LOCATOR = page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("PIM"));

    public void navigateToPimPage() {
        click(PIM_LOCATOR);
    }
}
