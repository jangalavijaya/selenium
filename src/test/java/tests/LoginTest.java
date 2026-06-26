package tests;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

import pages.LoginPage;

public class LoginTest extends BaseTest{
	
	@Test
	public void lgn() throws InterruptedException {

		LoginPage page = new LoginPage(driver);
		Thread.sleep(1000);
		page.login("standard_user","secret_sauce");
		
	}
	}


