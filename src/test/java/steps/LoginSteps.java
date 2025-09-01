package steps;

import actions.LoginActions;
import config.LoggerManager;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.apache.logging.log4j.Logger;
import pages.DashboardPage;
import pages.LoginPage;

public class LoginSteps {

    private final LoginPage loginPage = new LoginPage();
    private final DashboardPage dashboardPage = new DashboardPage();
    private final LoginActions loginActions = new LoginActions();
    private static final Logger log = LoggerManager.getLogger(LoginSteps.class);

    @Given("user navigates to login page")
    public void navigateToLoginPage() {
        log.info("Navigating to login page.");
        loginPage.navigateToLoginPage();
    }

    @When("user populates login field with valid credentials")
    public void populateFields() {
        log.info("Populating login fields with valid credentials.");
        loginActions.populateLoginFields();
    }

    @Then("user is redirected to dashboard page")
    public void assertRedirectToDashboardPage() {
        log.info("Verifying redirection to dashboard page.");
        dashboardPage.verifyRedirectToDashboard();
    }

    @When("user populates Username field with {} and Password field with {}")
    public void populateLoginFields(String username, String password) {
        log.info("Entering username: '{}' and password: '{}'.", username, password);
        loginPage.populateUsername(username);
        loginPage.populatePassword(password);
    }
}
