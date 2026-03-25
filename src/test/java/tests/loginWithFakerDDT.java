package tests;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

import BaseClass.DriverFactory;
import BaseClass.baseClass;
import pageLayer.LoginPage;
import utilities.DynamicData;

public class loginWithFakerDDT extends baseClass {

	//@Test(dataProvider="loginWithFaker",dataProviderClass=DynamicData.class,groups= {"regression"})
	public void fakerLogin(String email,String pwd) {
		LoginPage login=new LoginPage();
	login.enterUsername(email);
	login.enterPassword(pwd);
	login.loginClick();
	

}
	@Test(groups = {"regression"})
	public void debugTest() {
	    System.out.println("RUNNING REGRESSION");
	}
}