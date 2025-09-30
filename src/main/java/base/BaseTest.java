package base;

import driver.DriverFactory;
import driver.DriverManager;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import utils.ConfigReader;

public abstract class BaseTest {
    protected WebDriver driver;
    protected ConfigReader config;
    protected Logger log = LogManager.getLogger(this.getClass());

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        config = new ConfigReader();
        driver = DriverFactory.create(config.getBrowser(), config.isHeadless());
        DriverManager.setDriver(driver);
        log.info("Launching {} in headless={} at {}", config.getBrowser(), config.isHeadless(), config.getBaseUrl());
        driver.manage().window().maximize();
        driver.get(config.getBaseUrl());
        DriverFactory.applyImplicitWait(driver, config.getImplicitWait());
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            log.info("Quitting browser");
            driver.quit();
        }
        DriverManager.unload();
    }
}
