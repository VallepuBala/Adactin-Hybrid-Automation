package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class BookedItineraryPage extends BasePage {

    private final By orderIdSearch = By.id("order_id_text");
    private final By goBtn = By.id("search_hotel_id");

    public BookedItineraryPage(WebDriver driver, int explicitWait) {
        super(driver, explicitWait);
    }

    public void searchOrder(String orderId) {
        el(orderIdSearch).clear();
        el(orderIdSearch).sendKeys(orderId);
        click(goBtn);
    }

    public boolean isOrderPresent(String orderId) {
        return driver.getPageSource().contains(orderId);
    }

    public void cancelFirstOrder() {
        By firstCancel = By.cssSelector("input[value='Cancel Order']");
        click(firstCancel);
        driver.switchTo().alert().accept();
    }
}
