package tests.booking;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.*;
import utils.DateUtils;

import java.time.LocalDate;

public class BookingTests extends BaseTest {

    private void goToBookPage(String roomType) {
        new LoginPage(driver, config.getExplicitWait())
                .typeUsername(config.getUsername()).typePassword(config.getPassword()).clickLogin();
        String in = DateUtils.ddMMyyyy(LocalDate.now().plusDays(1));
        String out = DateUtils.ddMMyyyy(LocalDate.now().plusDays(2));
        new SearchHotelPage(driver, config.getExplicitWait())
                .selectLocation("Sydney").selectHotel("Hotel Creek").selectRoomType(roomType).selectRoomNos("1 - One")
                .setCheckIn(in).setCheckOut(out).setAdults("1 - One").setChildren("0 - None").submit();
        new SelectHotelPage(driver, config.getExplicitWait()).selectFirstAndContinue();
    }

    @Test
    public void TC_110_total_price_incl_gst() {
        goToBookPage("Standard");
        BookHotelPage bp = new BookHotelPage(driver, config.getExplicitWait());
        String price = driver.findElement(bp.finalPrice).getAttribute("value");
        Assert.assertTrue(price != null && price.length() > 0, "Final price should be shown");
    }

    @Test
    public void TC_111_summary_fields_match() {
        // Capture Select page values then compare on Book page
        new LoginPage(driver, config.getExplicitWait())
                .typeUsername(config.getUsername()).typePassword(config.getPassword()).clickLogin();
        String in = DateUtils.ddMMyyyy(LocalDate.now().plusDays(1));
        String out = DateUtils.ddMMyyyy(LocalDate.now().plusDays(2));
        new SearchHotelPage(driver, config.getExplicitWait())
                .selectLocation("Sydney").selectHotel("Hotel Creek").selectRoomType("Standard").selectRoomNos("1 - One")
                .setCheckIn(in).setCheckOut(out).setAdults("1 - One").setChildren("0 - None").submit();
        SelectHotelPage sp = new SelectHotelPage(driver, config.getExplicitWait());
        String hotelSel = driver.findElement(sp.hotelName).getAttribute("value");
        sp.selectFirstAndContinue();
        BookHotelPage bp = new BookHotelPage(driver, config.getExplicitWait());
        String hotelBook = driver.findElement(bp.hotelName).getAttribute("value");
        Assert.assertTrue(hotelBook.contains(hotelSel), "Hotel name should persist from Select to Book page");
    }

    @Test
    public void TC_112_final_billed_price_gst_math() {
        goToBookPage("Standard");
        BookHotelPage bp = new BookHotelPage(driver, config.getExplicitWait());
        String total = driver.findElement(bp.totalPrice).getAttribute("value").replaceAll("[^0-9.]", "");
        String finalP = driver.findElement(bp.finalPrice).getAttribute("value").replaceAll("[^0-9.]", "");
        try {
            double t = Double.parseDouble(total);
            double f = Double.parseDouble(finalP);
            Assert.assertTrue(Math.abs(f - (t * 1.10)) < 2.0, "Final price should be approx total + 10%");
        } catch (Exception e) {
            Assert.fail("Unable to parse prices");
        }
    }

    @Test
    public void TC_113_selected_data_matches() {
        goToBookPage("Deluxe");
        BookHotelPage bp = new BookHotelPage(driver, config.getExplicitWait());
        Assert.assertTrue(driver.findElement(bp.location).getAttribute("value").contains("Sydney"));
        Assert.assertTrue(driver.findElement(bp.roomType).getAttribute("value").toLowerCase().contains("deluxe"));
    }

    @Test
    public void TC_114_order_number_generated() {
        goToBookPage("Standard");
        BookHotelPage bp = new BookHotelPage(driver, config.getExplicitWait());
        bp.fillName("John","Doe").fillAddress("123 Test St")
          .fillCard("4111111111111111","VISA","March","2027","123");
        String order = bp.bookAndGetOrderNo();
        Assert.assertTrue(order != null && order.trim().length() > 0, "Order number should be generated");
    }
}
