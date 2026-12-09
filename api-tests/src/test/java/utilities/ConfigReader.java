package utilities;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 * Loads API settings from config.properties.
 */
public final class ConfigReader {

    private static final Properties PROPERTIES = new Properties();

    static {
        try (InputStream input = ConfigReader.class.getClassLoader().getResourceAsStream("config.properties")) {
            if (input == null) {
                throw new IllegalStateException("config.properties not found on test classpath");
            }
            PROPERTIES.load(input);
        } catch (IOException e) {
            throw new IllegalStateException("Failed to load config.properties", e);
        }
    }

    private ConfigReader() {
    }

    public static String getBaseUrl() {
        String override = System.getProperty("baseUrl");
        if (override != null && !override.isBlank() && !override.startsWith("${")) {
            return override.trim();
        }
        return PROPERTIES.getProperty("baseUrl").trim();
    }
}
