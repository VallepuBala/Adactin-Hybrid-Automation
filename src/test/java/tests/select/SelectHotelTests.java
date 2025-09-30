package tests.select;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.SearchHotelPage;
import pages.SelectHotelPage;
import pages.BookHotelPage;
import utils.DateUtils;

import java.time.LocalDate;

public class SelectHotelTests extends BaseTest {

    private SelectHotelPage goToSelectPage(String roomType, String rooms) {
        new LoginPage(driver, config.getExplicitWait())
                .typeUsername(config.getUsername()).typePassword(config.getPassword()).clickLogin();
        String in = DateUtils.ddMMyyyy(LocalDate.now().plusDays(1));
        String out = DateUtils.ddMMyyyy(LocalDate.now().plusDays(2));
        new SearchHotelPage(driver, config.getExplicitWait())
                .selectLocation("Sydney").selectHotel("Hotel Creek").selectRoomType(roomType).selectRoomNos(rooms)
                .setCheckIn(in).setCheckOut(out).setAdults("1 - One").setChildren("0 - None").submit();
        return new SelectHotelPage(driver, config.getExplicitWait());
    }

    @Test
    public void TC_104_location_persists_to_select_page() {
        SelectHotelPage sp = goToSelectPage("Standard", "1 - One");
        String loc = driver.findElement(sp.location).getAttribute("value");
        Assert.assertTrue(loc.contains("Sydney"), "Location should be Sydney on Select Hotel page");
    }

    @Test
    public void TC_105_dates_persist_to_book_page() {
        SelectHotelPage sp = goToSelectPage("Standard", "1 - One");
        sp.selectFirstAndContinue();
        BookHotelPage bp = new BookHotelPage(driver, config.getExplicitWait());
        String totalDays = driver.findElement(bp.totalDays).getAttribute("value").replaceAll("[^0-9]", "");
        Assert.assertTrue(Integer.parseInt(totalDays) >= 1, "Total days should be >= 1");
    }

    @Test
    public void TC_106_rooms_persist_to_select_page() {
        SelectHotelPage sp = goToSelectPage("Standard", "3 - Three");
        String rooms = driver.findElement(sp.rooms).getAttribute("value");
        Assert.assertTrue(rooms.startsWith("3"), "Rooms should reflect 3");
    }

    @Test
    public void TC_107_room_type_persists() {
        SelectHotelPage sp = goToSelectPage("Deluxe", "1 - One");
        String rtype = driver.findElement(sp.roomType).getAttribute("value");
        Assert.assertTrue(rtype.toLowerCase().contains("deluxe"), "Room type should be Deluxe on Select page");
    }

    @Test
    public void TC_108_total_price_excl_gst_present() {
        SelectHotelPage sp = goToSelectPage("Standard", "1 - One");
        String total = driver.findElement(sp.totalPrice).getAttribute("value");
        Assert.assertTrue(total != null && total.trim().length() > 0, "Total price should be shown on Select page");
    }
}
