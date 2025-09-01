package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import config.PropertyReader;

import java.util.Objects;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class LoginPage extends BasePage {
    private final String LOGIN_URL = PropertyReader.getProperty("app.url") + PropertyReader.getProperty("login.endpoint");
    private final Locator USERNAME_INPUT = page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Username"));
    private final Locator PASSWORD_INPUT = page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Password"));
    private final Locator LOGIN_BUTTON = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Login"));
    private final Locator REQUIRED_ERROR = page.getByText("Required");
    private final Locator INVALID_CREDENTIALS = page.getByText("Invalid credentials");


    public void navigateToLoginPage() {
        navigateTo(LOGIN_URL);
    }

    public boolean isOnPage() {
        return page.url().equals(LOGIN_URL);
    }

    public void populateUsername(String username) {
        fill(USERNAME_INPUT, username);
    }

    public void populatePassword(String password) {
        fill(PASSWORD_INPUT, password);
    }

    public void clickLoginButton() {
        click(LOGIN_BUTTON);
    }

    public void verifyErrorMessage(String message) {
        if (Objects.equals(message, "Required")) {
            assertThat(REQUIRED_ERROR).isVisible();
        } else if (Objects.equals(message, "Invalid credentials")) {
            assertThat(INVALID_CREDENTIALS).isVisible();
        }
    }
}
