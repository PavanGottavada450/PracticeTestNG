package Day30;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SearchPatientPage {
    WebDriver driver;

    By searchBox = By.id("quickSearch");

    public SearchPatientPage(WebDriver driver) {
        this.driver = driver;
    }

    public String getPlaceholderText() {
        return driver.findElement(searchBox).getAttribute("placeholder");
    }
}
