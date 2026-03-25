package tests;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import BaseClass.DriverFactory;
import BaseClass.baseClass;
import pageLayer.LoginPage;
import utilities.LognDataProvider;
public class dataDrivenLogin extends baseClass {

	@Test(dataProvider="loginDataProvider",dataProviderClass=LognDataProvider.class,groups = {"smoke", "regression"})
	public void dataDrivenLogin(String username,String password) {
		LoginPage login=new LoginPage();
		login.enterUsername(username);
		login.enterPassword(password);
		login.loginClick();
	}
	
}
