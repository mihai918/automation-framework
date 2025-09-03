package hooks;

import com.microsoft.playwright.Page;
import config.LoggerManager;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.ThreadContext;
import org.apache.logging.log4j.core.LoggerContext;
import config.PlaywrightManager;

import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Hooks {
    private static final Logger log = LoggerManager.getLogger(Hooks.class);

    @Before
    public void setup(Scenario scenario) {
        LoggerManager.configureScenarioLogger(scenario.getName());
        LoggerContext loggerContext = (LoggerContext) LogManager.getContext(false);
        loggerContext.reconfigure();
        ThreadContext.put("scenarioName", scenario.getName());

        log.info("Starting scenario: {}", scenario.getName());
        PlaywrightManager.init();
    }


    @After
    public void tearDown(Scenario scenario) {
        Page page = PlaywrightManager.getPage();

        try {
            byte[] screenshot = page.screenshot();

            String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
            String fileName = scenario.getName().replaceAll("[^a-zA-Z0-9_-]", "_") + "_" + timestamp + ".png";

            Path screenshotPath = Path.of("target", "screenshots", fileName);
            Files.createDirectories(screenshotPath.getParent());
            Files.write(screenshotPath, screenshot);
            log.info("Screenshot saved to: {}", screenshotPath.toAbsolutePath());

            scenario.attach(screenshot, "image/png", scenario.getName());
            log.info("Screenshot attached to scenario");
        } catch (Exception e) {
            log.error("Error taking screenshot: {}", e.getMessage());
        }

        if (scenario.isFailed()) {
            log.error("Scenario FAILED: {}", scenario.getName());
        } else {
            log.info("Scenario PASSED: {}", scenario.getName());
        }

        PlaywrightManager.tearDown();
        ThreadContext.clearAll();
        log.info("Finished scenario: {}", scenario.getName());
    }
}
