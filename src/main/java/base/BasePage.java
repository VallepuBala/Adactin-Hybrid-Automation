package base;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import utils.WaitUtils;

public abstract class BasePage {
    protected WebDriver driver;
    protected WaitUtils wait;
    protected Logger log = LogManager.getLogger(this.getClass());

    public BasePage(WebDriver driver, int explicitWait) {
        this.driver = driver;
        this.wait = new WaitUtils(driver, explicitWait);
    }

    protected WebElement el(By locator) {
        return wait.visible(locator);
    }

    protected void click(By locator) {
        log.info("Click: {}", locator);
        wait.clickable(locator).click();
    }
}
