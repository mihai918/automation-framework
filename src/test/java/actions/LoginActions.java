package actions;

import config.PropertyReader;
import pages.LoginPage;

public class LoginActions {

    private final LoginPage loginPage = new LoginPage();
    private static final String USERNAME = PropertyReader.getProperty("username");
    private static final String PASSWORD = PropertyReader.getProperty("password");

    public void populateLoginFields() {
        loginPage.populateUsername(USERNAME);
        loginPage.populatePassword(PASSWORD);
    }

    public void loginAsAdmin() {
        loginPage.navigateToLoginPage();
        populateLoginFields();
        loginPage.clickLoginButton();
    }
}
