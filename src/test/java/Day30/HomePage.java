package Day30;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {
    WebDriver driver;

    By toggleIcon = By.xpath("//span[@class='toggle-icon']");
    By searchPatient = By.xpath("//a[contains(text(),'Search Patient')]");
    By registerPatient = By.xpath("//a[contains(text(),'Register Patient')]");

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    public String getTitle() {
        return driver.getTitle();
    }

    public String getUrl() {
        return driver.getCurrentUrl();
    }

    public void clickToggleIcon() {
        driver.findElement(toggleIcon).click();
    }

    public boolean isSearchPatientVisible() {
        return driver.findElement(searchPatient).isDisplayed();
    }

    public boolean isRegisterPatientVisible() {
        return driver.findElement(registerPatient).isDisplayed();
    }

    public void goToSearchPatient() {
        driver.findElement(searchPatient).click();
    }

    public void goToRegisterPatient() {
        driver.findElement(registerPatient).click();
    }
}
