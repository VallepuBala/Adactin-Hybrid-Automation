package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SelectHotelPage extends BasePage {
    private final By radio = By.id("radiobutton_0");
    private final By cont = By.id("continue");

    public final By hotelName = By.id("hotel_name_0");
    public final By location = By.id("location_0");
    public final By rooms = By.id("rooms_0");
    public final By roomType = By.id("room_type_0");
    public final By totalPrice = By.id("total_price_0");

    public SelectHotelPage(WebDriver driver, int explicitWait) {
        super(driver, explicitWait);
    }

    public void selectFirstAndContinue() {
        click(radio);
        click(cont);
    }
}
