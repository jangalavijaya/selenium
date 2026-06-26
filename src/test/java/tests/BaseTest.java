package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;


public class BaseTest {
	WebDriver driver;
	@BeforeMethod
	public void setup() throws InterruptedException {
		driver = new ChromeDriver();
		Thread.sleep(2000);
		driver.get("https://www.saucedemo.com/");
	}
	@AfterMethod
	public void teardown() {
		if(driver !=null) {
			driver.quit();
		}
	}
}
	
	
	
