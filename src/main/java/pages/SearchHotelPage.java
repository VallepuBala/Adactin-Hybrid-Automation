package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class SearchHotelPage extends BasePage {
    public final By location = By.id("location");
    public final By hotels = By.id("hotels");
    public final By roomType = By.id("room_type");
    public final By roomNos = By.id("room_nos");
    public final By checkIn = By.id("datepick_in");
    public final By checkOut = By.id("datepick_out");
    public final By adultRoom = By.id("adult_room");
    public final By childRoom = By.id("child_room");
    public final By submit = By.id("Submit");

    public final By checkInError = By.id("checkin_span");
    public final By checkOutError = By.id("checkout_span");

    public SearchHotelPage(WebDriver driver, int explicitWait) {
        super(driver, explicitWait);
    }

    public SearchHotelPage selectLocation(String text) {
        new Select(el(location)).selectByVisibleText(text);
        return this;
    }
    public SearchHotelPage selectHotel(String text) {
        new Select(el(hotels)).selectByVisibleText(text);
        return this;
    }
    public SearchHotelPage selectRoomType(String text) {
        new Select(el(roomType)).selectByVisibleText(text);
        return this;
    }
    public SearchHotelPage selectRoomNos(String text) {
        new Select(el(roomNos)).selectByVisibleText(text);
        return this;
    }
    public SearchHotelPage setCheckIn(String ddMMyyyy) {
        el(checkIn).clear(); el(checkIn).sendKeys(ddMMyyyy);
        return this;
    }
    public SearchHotelPage setCheckOut(String ddMMyyyy) {
        el(checkOut).clear(); el(checkOut).sendKeys(ddMMyyyy);
        return this;
    }
    public SearchHotelPage setAdults(String text) {
        new Select(el(adultRoom)).selectByVisibleText(text);
        return this;
    }
    public SearchHotelPage setChildren(String text) {
        new Select(el(childRoom)).selectByVisibleText(text);
        return this;
    }
    public void submit() {
        click(submit);
    }
}
