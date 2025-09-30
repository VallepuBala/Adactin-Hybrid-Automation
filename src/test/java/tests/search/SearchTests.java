package tests.search;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.SearchHotelPage;
import pages.LoginPage;
import utils.DateUtils;

import java.time.LocalDate;

public class SearchTests extends BaseTest {

    @Test
    public void TC_102_checkout_later_than_checkin_error() {
        new LoginPage(driver, config.getExplicitWait())
                .typeUsername(config.getUsername()).typePassword(config.getPassword()).clickLogin();
        SearchHotelPage s = new SearchHotelPage(driver, config.getExplicitWait());
        String checkIn = DateUtils.ddMMyyyy(LocalDate.now().plusDays(7));
        String checkOut = DateUtils.ddMMyyyy(LocalDate.now().plusDays(5));
        s.selectLocation("Sydney").selectHotel("Hotel Creek").selectRoomType("Standard").selectRoomNos("1 - One")
         .setCheckIn(checkIn).setCheckOut(checkOut).setAdults("1 - One").setChildren("0 - None").submit();
        String page = driver.getPageSource().toLowerCase();
        Assert.assertTrue(page.contains("check-in-date should not be later") || page.contains("check-out date shall be after"),
                "Should show check-in/check-out validation error");
    }

    @Test
    public void TC_103_past_dates_error() {
        new LoginPage(driver, config.getExplicitWait())
                .typeUsername(config.getUsername()).typePassword(config.getPassword()).clickLogin();
        SearchHotelPage s = new SearchHotelPage(driver, config.getExplicitWait());
        String checkIn = DateUtils.ddMMyyyy(LocalDate.now().minusDays(5));
        String checkOut = DateUtils.ddMMyyyy(LocalDate.now().minusDays(3));
        s.selectLocation("Sydney").selectHotel("Hotel Creek").selectRoomType("Standard").selectRoomNos("1 - One")
         .setCheckIn(checkIn).setCheckOut(checkOut).setAdults("1 - One").setChildren("0 - None").submit();
        String page = driver.getPageSource().toLowerCase();
        Assert.assertTrue(page.contains("enter valid dates") || page.contains("check-in-date should not be later"),
                "Should show validation error for past dates");
    }
}
