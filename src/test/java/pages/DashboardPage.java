package pages;

import config.PropertyReader;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class DashboardPage extends BasePage {

    private final String DASHBOARD_URL = PropertyReader.getProperty("app.url") + PropertyReader.getProperty("dashboard.endpoint");

    public void verifyRedirectToDashboard() {
        String currentUrl = page.url();
        assertEquals(DASHBOARD_URL,currentUrl);
    }
}
