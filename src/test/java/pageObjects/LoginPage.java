package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {

	public LoginPage(WebDriver driver) {
		super(driver);
		
	}
	
	@FindBy(xpath="//input[@id='user-name']")
	WebElement txtusername;
	
	@FindBy(xpath="//input[@id='password']")
	WebElement txtpassword;
	
	@FindBy(xpath="//input[@id='login-button']")
	WebElement btnLogin;
	
	@FindBy(xpath="//div[@class='app_logo']")
	WebElement header;
	
	@FindBy(xpath="//button[text()='Open Menu']")
	WebElement Menu;
	
	@FindBy(xpath="//a[@id='logout_sidebar_link']")
	WebElement btnLogout;
	
	
	public void setUsername(String username) {
		txtusername.sendKeys(username);
	}
	
	public void setPassword(String Password) {
		txtpassword.sendKeys(Password);
	}
	
	public void clickLogin() {
		btnLogin.click();
	}
	
	public boolean isTitleDisplayed() {
		try {
			return(header.isDisplayed());
		}catch(Exception e) {
			return false;
		}
	}
	public void clickMenu() {
		Menu.click();
	}
	public void clickLogout() {
		btnLogout.click();
	}

}
