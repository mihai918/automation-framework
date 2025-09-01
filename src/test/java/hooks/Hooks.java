package hooks;

import config.LoggerManager;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.ThreadContext;
import org.apache.logging.log4j.core.LoggerContext;
import config.PlaywrightManager;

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
