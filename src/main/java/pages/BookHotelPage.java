package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class BookHotelPage extends BasePage {

    private final By firstName = By.id("first_name");
    private final By lastName = By.id("last_name");
    private final By address = By.id("address");
    private final By ccNum = By.id("cc_num");
    private final By ccType = By.id("cc_type");
    private final By ccExpMonth = By.id("cc_exp_month");
    private final By ccExpYear = By.id("cc_exp_year");
    private final By cvv = By.id("cc_cvv");
    private final By bookNow = By.id("book_now");
    private final By orderNo = By.id("order_no");

    public final By hotelName = By.id("hotel_name");
    public final By location = By.id("location");
    public final By roomType = By.id("room_type");
    public final By totalDays = By.id("total_days");
    public final By pricePerNight = By.id("price_night");
    public final By totalPrice = By.id("total_price");
    public final By finalPrice = By.id("final_price_incl_tax");

    public BookHotelPage(WebDriver driver, int explicitWait) {
        super(driver, explicitWait);
    }

    public BookHotelPage fillName(String f, String l) {
        el(firstName).clear(); el(firstName).sendKeys(f);
        el(lastName).clear(); el(lastName).sendKeys(l);
        return this;
    }

    public BookHotelPage fillAddress(String addr) {
        el(address).clear(); el(address).sendKeys(addr);
        return this;
    }

    public BookHotelPage fillCard(String number, String type, String expMonth, String expYear, String cvvText) {
        el(ccNum).clear(); el(ccNum).sendKeys(number);
        new Select(el(ccType)).selectByVisibleText(type);
        new Select(el(ccExpMonth)).selectByVisibleText(expMonth);
        new Select(el(ccExpYear)).selectByVisibleText(expYear);
        el(cvv).clear(); el(cvv).sendKeys(cvvText);
        return this;
    }

    public String bookAndGetOrderNo() {
        click(bookNow);
        try { Thread.sleep(4000);} catch (InterruptedException ignored){}
        return el(orderNo).getAttribute("value");
    }
}
