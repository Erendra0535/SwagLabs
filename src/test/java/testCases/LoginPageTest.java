package testCases;

import org.testng.annotations.Test;

import pageObjects.LoginPage;
import testBase.BaseClass;

public class LoginPageTest extends BaseClass {

	@Test
	public void loginmethod() {
		logger.info("---------LoginPageTest------");
		
		LoginPage lp= new LoginPage(driver);
		
		
		lp.setUsername(p.getProperty("Username"));
		lp.setPassword(p.getProperty("Password"));
		lp.clickLogin();
		
		
		}
		
		
	}
	

