package config;

import java.io.File;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class LoggerManager {

    private static final DateTimeFormatter TIMESTAMP_PATTERN = DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss");
    private static final String CHAR_REGEX = "[^a-zA-Z0-9]";
    private static final String LOGS_FOLDER_PATH = PropertyReader.getProperty("log.folder.base");

    public static Logger getLogger(Class<?> clazz) {
        return LogManager.getLogger(clazz);
    }

    public static void configureScenarioLogger(String scenarioName) {
        Logger log = LogManager.getLogger(LoggerManager.class);

        String timestamp = LocalDateTime.now().format(TIMESTAMP_PATTERN);
        String fileName = scenarioName.replaceAll(CHAR_REGEX, "_");
        String logFileName = fileName + "_" + timestamp + ".log";

        String scenarioDirPath = LOGS_FOLDER_PATH + "/scenario";
        File scenarioDir = new File(scenarioDirPath);
        if (!scenarioDir.exists()) {
            if (!scenarioDir.mkdirs()) {
                log.error("Failed to create scenario logs folder: {}", scenarioDir.getPath());
            }
        }

        String fullLogFilePath = scenarioDirPath + "/" + logFileName;

        System.setProperty("SCENARIO_FILE", fullLogFilePath);

        log.debug("SCENARIO_FILE property set to: {}", System.getProperty("SCENARIO_FILE"));
        log.info("Scenario log file set: {}", fullLogFilePath);
    }
}