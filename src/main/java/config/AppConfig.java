package config;

import exception.ConfigLoadException;

import java.io.InputStream;
import java.util.Properties;

public final class AppConfig {

    private AppConfig() {}

    private static final Properties properties = new Properties();

    static {
        try (InputStream input = AppConfig.class
                .getClassLoader()
                .getResourceAsStream("config.properties")) {

            properties.load(input);
        } catch (Exception e) {
            throw new ConfigLoadException("Cannot load config.properties", e);
        }
    }

    public static String getBaseUrl() {
        return properties.getProperty("base.url");
    }

    public static boolean getApiLogging() {
        return Boolean.parseBoolean(properties.getProperty("apiLogging", "false"));
    }
}
