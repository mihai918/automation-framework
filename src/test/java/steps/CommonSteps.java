package steps;

import actions.LoginActions;
import config.LoggerManager;
import enums.Button;
import exceptions.UiException;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.apache.logging.log4j.Logger;
import pages.*;

public class CommonSteps {

    private final SidePanel sidePanel = new SidePanel();
    private final LoginActions loginActions = new LoginActions();
    private final AddEmployeePage addEmployeePage = new AddEmployeePage();
    private final EmployeeListPage employeeListPage = new EmployeeListPage();
    private final LoginPage loginPage = new LoginPage();
    private static final Logger log = LoggerManager.getLogger(CommonSteps.class);

    @Given("user logs in as Admin")
    public void loginAsAdmin() {
        log.info("Logging in as Admin");
        loginActions.loginAsAdmin();
    }

    @When("user navigates to PIM page")
    public void navigateToPimPage() {
        log.info("Navigating to PIM page");
        sidePanel.navigateToPimPage();
    }

    @Then("an error message {string} is shown")
    public void assertErrorMessageDisplayed(String message) {
        log.info("Verifying that the error message '{}' is shown.", message);

        if (loginPage.isOnPage()) {
            loginPage.verifyErrorMessage(message);
        }
        else if (addEmployeePage.isOnPage()) {
            addEmployeePage.assertErrorIsDisplayed();
        }
        else {
            throw new UiException("Unknown page for verifying error message");
        }
    }

    @When("user clicks the {} button")
    public void clickButton(Button button) {
        switch (button) {
            case SAVE -> addEmployeePage.clickSaveButton();
            case LOGIN -> loginPage.clickLoginButton();
            case SEARCH -> employeeListPage.clickSearchButton();
            case RESET -> employeeListPage.clickResetButton();
            default -> throw new UiException("Unsupported button: " + button);
        }
    }
}
