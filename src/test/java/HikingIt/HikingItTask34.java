package HikingIt;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class HikingItTask34 {
	
	WebDriver driver;
	
	@BeforeMethod
	public void setUp() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.amazon.in");
	}
	
	@AfterMethod
	public void tearDown() {
		if( driver != null) {
			driver.quit();
		}
	}
	
	@Test
	public void HikingItTask3() {
		
		driver.findElement(By.id("nav-link-accountList")).click();
		
		//enter usernumber or number
		WebElement signinTextBox = driver.findElement(By.id("ap_email_login"));
		signinTextBox.sendKeys("8074057527");
		driver.findElement(By.id("continue")).click();
		
		// enter password
		WebElement passTextBox = driver.findElement(By.id("ap_password"));
		passTextBox.sendKeys("Pavan@123");
		driver.findElement(By.id("signInSubmit")).click();
		
		//assertions
		WebElement accountName = driver.findElement(By.id("nav-link-accountList-nav-line-1"));
		
		String expected = "Hello";
		String actual = accountName.getText();
		
		Assert.assertTrue(actual.contains(expected), "Login Failed");
	}
	
	
}
