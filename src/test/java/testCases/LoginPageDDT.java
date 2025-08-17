package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.LoginPage;
import testBase.BaseClass;
import utilities.DataProviders;

public class LoginPageDDT extends BaseClass {
	@Test(dataProvider="loginData",dataProviderClass=DataProviders.class)
	public void loginwithDDT(String uname,String pwd) throws InterruptedException {
		LoginPage login= new LoginPage(driver);
		
		login.setUsername(uname);
		login.setPassword(pwd);
		login.clickLogin();
		
		boolean title=login.isTitleDisplayed();
		if(title==true) {
			Assert.assertTrue(true);
			Thread.sleep(3000);
			login.clickMenu();
			Thread.sleep(3000);
			login.clickLogout();
			driver.switchTo().alert().accept();
		}
		else {
			driver.navigate().refresh();
		}
		
		
	}

}
