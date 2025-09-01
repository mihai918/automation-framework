package helpers;

import config.LoggerManager;
import org.apache.logging.log4j.Logger;

import java.util.Random;

public class NumberGenerator {

    private static final Logger log = LoggerManager.getLogger(NumberGenerator.class);

    public static int generateEmployeeId() {
        Random random = new Random();
        int generatedId = random.nextInt(5000) + 5000;
        log.debug("Generated a new employee ID: {}", generatedId);

        return generatedId;
    }
}
