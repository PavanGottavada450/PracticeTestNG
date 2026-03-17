package Day30;

import org.testng.Assert;
import org.testng.annotations.Test;
//import BaseTest;
//import LoginPage;
//import HomePage;

public class LoginTest extends BaseTest {

    @Test
    public void verifyLoginAndHomePage() {
        driver.get("https://healthapp.yaksha.com/");

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("admin", "pass123");

//        HomePage homePage = new HomePage(driver);

        Assert.assertEquals(driver.getTitle(), "DanpheHealth", "Title mismatch!");
        Assert.assertEquals(driver.getCurrentUrl(), "https://healthapp.yaksha.com/Home/Index#/", "URL mismatch!");
    }
}	
