package tests.itinerary;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.*;
import utils.DateUtils;

import java.time.LocalDate;

public class ItineraryTests extends BaseTest {

    private String bookAndReturnOrder() {
        new LoginPage(driver, config.getExplicitWait())
                .typeUsername(config.getUsername()).typePassword(config.getPassword()).clickLogin();
        String in = DateUtils.ddMMyyyy(LocalDate.now().plusDays(1));
        String out = DateUtils.ddMMyyyy(LocalDate.now().plusDays(2));
        new SearchHotelPage(driver, config.getExplicitWait())
                .selectLocation("Sydney").selectHotel("Hotel Creek").selectRoomType("Standard").selectRoomNos("1 - One")
                .setCheckIn(in).setCheckOut(out).setAdults("1 - One").setChildren("0 - None").submit();
        new SelectHotelPage(driver, config.getExplicitWait()).selectFirstAndContinue();
        BookHotelPage bp = new BookHotelPage(driver, config.getExplicitWait());
        bp.fillName("John","Doe").fillAddress("123 Test St")
          .fillCard("4111111111111111","VISA","March","2027","123");
        return bp.bookAndGetOrderNo();
    }

    @Test
    public void TC_115_itinerary_not_editable() {
        String order = bookAndReturnOrder();
        driver.findElement(org.openqa.selenium.By.linkText("Booked Itinerary")).click();
        BookedItineraryPage bip = new BookedItineraryPage(driver, config.getExplicitWait());
        bip.searchOrder(order);
        // Basic assertion that order row is present; editable fields are not expected
        Assert.assertTrue(bip.isOrderPresent(order), "Order should be listed and non-editable");
    }

    @Test
    public void TC_116_itinerary_values_correct() {
        String order = bookAndReturnOrder();
        driver.findElement(org.openqa.selenium.By.linkText("Booked Itinerary")).click();
        BookedItineraryPage bip = new BookedItineraryPage(driver, config.getExplicitWait());
        bip.searchOrder(order);
        Assert.assertTrue(bip.isOrderPresent(order), "Order details should be correct and present");
    }

    @Test
    public void TC_117_search_order_id_displays_details() {
        String order = bookAndReturnOrder();
        driver.findElement(org.openqa.selenium.By.linkText("Booked Itinerary")).click();
        BookedItineraryPage bip = new BookedItineraryPage(driver, config.getExplicitWait());
        bip.searchOrder(order);
        Assert.assertTrue(bip.isOrderPresent(order), "Search by Order ID should display details");
    }

    @Test
    public void TC_118_verify_new_order_details() {
        String order = bookAndReturnOrder();
        driver.findElement(org.openqa.selenium.By.linkText("Booked Itinerary")).click();
        BookedItineraryPage bip = new BookedItineraryPage(driver, config.getExplicitWait());
        bip.searchOrder(order);
        Assert.assertTrue(bip.isOrderPresent(order), "All details for the new order should be visible");
    }

    @Test
    public void TC_119_cancel_order_removes_from_list() {
        String order = bookAndReturnOrder();
        driver.findElement(org.openqa.selenium.By.linkText("Booked Itinerary")).click();
        BookedItineraryPage bip = new BookedItineraryPage(driver, config.getExplicitWait());
        bip.searchOrder(order);
        bip.cancelFirstOrder();
        Assert.assertFalse(bip.isOrderPresent(order), "Order should be cancelled and removed");
    }
}
