package tests.login;

import base.BaseTest;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;

public class LoginTests extends BaseTest {

    @Test
    public void TC_101_valid_login() {
        new LoginPage(driver, config.getExplicitWait())
                .typeUsername(config.getUsername())
                .typePassword(config.getPassword())
                .clickLogin();
        boolean isVisible = driver.findElements(By.id("location")).size() > 0;
        Assert.assertTrue(isVisible, "Search form should be visible after login");
    }

    @Test
    public void TC_109_logout_works() {
        new LoginPage(driver, config.getExplicitWait())
                .typeUsername(config.getUsername())
                .typePassword(config.getPassword())
                .clickLogin();
        driver.findElement(By.linkText("Logout")).click();
        String title = driver.getTitle().toLowerCase();
        String page = driver.getPageSource().toLowerCase();
        Assert.assertTrue(title.contains("logout") || page.contains("successfully logged out"),
                "Should land on logged out confirmation");
    }

    @Test
    public void TC_120_page_titles_reflect_objective() {
        new LoginPage(driver, config.getExplicitWait())
                .typeUsername(config.getUsername())
                .typePassword(config.getPassword())
                .clickLogin();
        Assert.assertTrue(driver.getTitle().toLowerCase().contains("search"),
                "Search page title should indicate Search");
        driver.findElement(By.linkText("Booked Itinerary")).click();
        Assert.assertTrue(driver.getTitle().toLowerCase().contains("booked"),
                "Booked Itinerary page title should indicate Booked Itinerary");
    }
}
