package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

    private final By username = By.id("username");
    private final By password = By.id("password");
    private final By loginBtn = By.id("login");

    public LoginPage(WebDriver driver, int explicitWait) {
        super(driver, explicitWait);
    }

    public LoginPage typeUsername(String user) {
        log.info("Typing username");
        el(username).clear();
        el(username).sendKeys(user);
        return this;
    }

    public LoginPage typePassword(String pass) {
        log.info("Typing password");
        el(password).clear();
        el(password).sendKeys(pass);
        return this;
    }

    public void clickLogin() {
        click(loginBtn);
    }
}
