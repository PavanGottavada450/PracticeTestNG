package example;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.*;

public class demoForm {
	
	WebDriver driver;
	
	@BeforeMethod
	public void setUp() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demo.automationtesting.in/Register.html");
	}
	
	@AfterMethod
	public void tearDoen() {	
		if(driver != null) {
			driver.quit();
		}
	}
	
	@Test
	public void testcase1() {
		Assert.assertEquals(driver.getTitle(), "Register");
	}

	@Test
	public void testcase23() throws InterruptedException {
		driver.findElement(By.xpath("//a[text()='SwitchTo']")).click();
		driver.findElement(By.xpath("//a[text()='Alerts']")).click();
		Assert.assertEquals(driver.getTitle(), "Alerts");
		driver.findElement(By.xpath("//button[@class='btn btn-danger']")).click();
		Alert alert = driver.switchTo().alert();
		Thread.sleep(5000);
		Assert.assertEquals(alert.getText(), "I am an alert box!");
		alert.accept();	
	}
	
	@Test
	public void testcase4() {
		driver.findElement(By.xpath("//a[text()='Register']")).click();
		driver.findElement(By.xpath("//input[@placeholder='First Name']")).clear();
		driver.findElement(By.xpath("//input[@placeholder='First Name']")).sendKeys("pavan");
		driver.findElement(By.xpath("//input[@placeholder='Last Name']")).clear();
		driver.findElement(By.xpath("//input[@placeholder='Last Name']")).sendKeys("g");
		driver.findElement(By.xpath("//textarea[@class='form-control ng-pristine ng-untouched ng-valid']")).clear();
		driver.findElement(By.xpath("//textarea[@class='form-control ng-pristine ng-untouched ng-valid']")).sendKeys("asdfa sada as");
		driver.findElement(By.xpath("//input[@type='email']")).clear();
		driver.findElement(By.xpath("//input[@type='email']")).sendKeys("asfdd@gmail.com");
		driver.findElement(By.xpath("//input[@type='tel']")).clear();
		driver.findElement(By.xpath("//input[@type='tel']")).sendKeys("7896541236");
		driver.findElement(By.xpath("//input[@value='Male']")).click();
		driver.findElement(By.xpath("//input[@id='checkbox1']")).click();
		driver.findElement(By.xpath("//input[@id='checkbox2']")).click();
		driver.findElement(By.xpath("//input[@id='checkbox3']")).click();

		
	}
	
	@Test
	public void testcase5() {
		driver.findElement(By.xpath("//span[@role='combobox']")).click();
		driver.findElement(By.xpath("//li[text()='Australia']")).click();
		Assert.assertEquals(driver.findElement(By.xpath("//span[@role='combobox']")).getText(), "Australia");
		
	}
	
	@Test
	public void testcase7() {
		WebElement yearDrop = driver.findElement(By.id("yearbox"));
		WebElement monthDrop = driver.findElement(By.xpath("//select[@placeholder='Month']"));
		WebElement dayDrop = driver.findElement(By.id("daybox"));
		
		Select year = new Select(yearDrop);
		year.selectByValue("1996");
		
		Select month = new Select(monthDrop);
		month.selectByVisibleText("June");
		
		Select day = new Select(dayDrop);
		day.selectByValue("24");
		
		Assert.assertTrue(yearDrop.isDisplayed());
		Assert.assertTrue(monthDrop.isDisplayed());
		Assert.assertTrue(dayDrop.isDisplayed());
	}
}
