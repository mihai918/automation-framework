package config;

import com.microsoft.playwright.*;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class PlaywrightManager {

    private static Playwright playwright;
    private static Browser browser;
    private static BrowserContext context;
    private static Page page;
    private static final Logger log = LogManager.getLogger(PlaywrightManager.class);
    private static final boolean headless = Boolean.parseBoolean(PropertyReader.getProperty("headless"));

    private PlaywrightManager() {}

    public static void init() {
        initPlaywright();

        if (context != null) {
            page = context.newPage();
        } else {
            throw new IllegalStateException("Context not initialized - cannot create Page");
        }
    }

    public static void tearDown() {
        if (context != null) context.close();
        if (browser != null) browser.close();
        if (playwright != null) playwright.close();

        log.info("Playwright resources closed");

        playwright = null;
        browser = null;
        context = null;
        page = null;
    }

    private static void initPlaywright() {
        try {
            playwright = Playwright.create();
            String browserName = PropertyReader.getProperty("browser").toLowerCase();

            switch (browserName) {
                case "firefox":
                    browser = playwright.firefox().launch(new BrowserType.LaunchOptions().setHeadless(headless));
                    break;
                case "webkit":
                    browser = playwright.webkit().launch(new BrowserType.LaunchOptions().setHeadless(headless));
                    break;
                default:
                    browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(headless));
                    break;
            }

            context = browser.newContext();
        } catch (Exception e) {
            log.error("Error initializing Playwright: {}", e.getMessage());
            throw new RuntimeException(e);
        }
    }

    public static Page getPage() {
        if (page == null) {
            throw new IllegalStateException("Playwright Page has not been initialized. Call PlaywrightManager.init() first.");
        }
        return page;
    }
}
