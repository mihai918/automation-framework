package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import static config.PlaywrightManager.getPage;

public abstract class BasePage {
    private static final Logger log = LogManager.getLogger(BasePage.class);
    protected final Page page;

    protected BasePage() {
        this.page = getPage();
    }

    protected void click(Locator locator) {
        log.debug("Clicking on element: {}", locator);
        locator.click();
    }

    protected void fill(Locator locator, String value) {
        log.debug("Filling element: {} with value: {}", locator, value);
        locator.fill(value);
    }

    protected void navigateTo(String url) {
        log.debug("Navigating to URL: {}", url);
        page.navigate(url);
    }
}
