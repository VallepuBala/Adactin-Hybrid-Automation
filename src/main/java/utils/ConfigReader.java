package utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {
    private final Properties props = new Properties();

    public ConfigReader() {
        try (FileInputStream fis = new FileInputStream("src/test/resources/config.properties")) {
            props.load(fis);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load config.properties", e);
        }
    }

    public String getBaseUrl() { return props.getProperty("baseUrl").trim(); }
    public String getBrowser() { return props.getProperty("browser", "chrome").trim(); }
    public int getImplicitWait() { return Integer.parseInt(props.getProperty("implicitWait", "5").trim()); }
    public int getExplicitWait() { return Integer.parseInt(props.getProperty("explicitWait", "10").trim()); }
    public boolean isHeadless() { return Boolean.parseBoolean(props.getProperty("headless", "false").trim()); }
    public String getUsername() { return props.getProperty("username", "").trim(); }
    public String getPassword() { return props.getProperty("password", "").trim(); }
}
