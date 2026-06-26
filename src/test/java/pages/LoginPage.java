package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;



public class LoginPage {
	WebDriver driver;	
	
		
	@FindBy(id="user-name")
	private WebElement usernamefiled;
	@FindBy(id="password")
	private WebElement passwordField;
	@FindBy(id="login-button")
    private WebElement loginbutton;
	
	public void enterusername(String uname) {
		usernamefiled.sendKeys(uname);
		
		
	}
	
	public void enterpassword(String pwd){
		 passwordField.sendKeys(pwd);
		
	}
	
	public void clicklogin() {
		loginbutton.click();
		
		
	}
	public LoginPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
		
	}
	public void login(String uname, String passwrd) {
		enterusername(uname);
		enterpassword(passwrd);
		clicklogin();
		
		
		
		
	}
	
	

}
