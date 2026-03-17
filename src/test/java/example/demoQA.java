package example;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;

public class demoQA {

	WebDriver driver;
	
	@BeforeMethod
	public void setUp() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demoqa.com/browser-windows");
	}
	
	@AfterMethod
	public void tearDown() {
		if(driver != null) {
			driver.quit();
		}
	}
	
	@Test
	public void demo() {
		String mainWindow = driver.getWindowHandle();
		
		driver.findElement(By.id("tabButton")).click();
		
		Set<String> allHandles = driver.getWindowHandles();
		for (String handle : allHandles) {
			if(!handle.equals(mainWindow)) {
				driver.switchTo().window(handle);
			}
		}
		
//		WebElememt msg = driver.findElement(By.id("sampleHeading"));
//		Assert.assertT
		
	}
	
}
