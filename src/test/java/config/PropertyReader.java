package config;

import org.apache.logging.log4j.Logger;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class PropertyReader {
    private static Properties properties;
    private static final Logger log = LoggerManager.getLogger(PropertyReader.class);
    private static final String APPLICATION_FILE_PATH = "src/test/resources/config/appsettings.properties";

    private PropertyReader() {}

    public static void loadProperties() {
        if (properties == null) {
            try (FileInputStream input = new FileInputStream(APPLICATION_FILE_PATH)) {
                properties = new Properties();
                log.info("Loading properties from: {}", APPLICATION_FILE_PATH);
                properties.load(input);
                log.info("Properties loaded successfully.");
            } catch (IOException ex) {
                log.error("Failed to load properties file: {}", APPLICATION_FILE_PATH, ex);
                throw new RuntimeException("Error loading properties file from " + APPLICATION_FILE_PATH, ex);
            }
        } else {
            log.debug("Properties already loaded, skipping reload");
        }
    }

    public static String getProperty(String key) {
        if (properties == null) {
            log.warn("Properties not loaded yet. Calling loadProperties().");
            loadProperties();
        }

        String value = properties.getProperty(key);

        if (value == null) {
            log.error("Property '{}' not found in file: {}", key, APPLICATION_FILE_PATH);
            throw new RuntimeException("Property '" + key + "' not found in " + APPLICATION_FILE_PATH);
        }

        return value;
    }
}
