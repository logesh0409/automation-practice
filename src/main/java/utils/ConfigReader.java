package utils;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigReader {

    private static final Properties PROPERTIES = new Properties();

    static {
        loadProperties();
    }

    private static void loadProperties() {
        try (InputStream input = ConfigReader.class.getClassLoader().getResourceAsStream("config/config.properties")) {
            if (input == null) {
                throw new IllegalStateException("config/config.properties was not found on the classpath");
            }
            PROPERTIES.load(input);
        } catch (IOException e) {
            throw new IllegalStateException("Unable to load configuration", e);
        }
    }

    public static String getBrowser() {
        return get("browser", "chrome");
    }

    public static String getBaseUrl() {
        return get("baseURL", "https://testpages.eviltester.com");
    }

    public static int getTimeout() {
        return Integer.parseInt(get("timeout", "100"));
    }

    private static String get(String key, String defaultValue) {
        return PROPERTIES.getProperty(key, defaultValue);
    }
}
