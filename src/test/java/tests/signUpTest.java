package tests;

import org.testng.annotations.Test;

import BaseClass.DriverFactory;
import BaseClass.baseClass;
import pageLayer.signUpPage;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
public class signUpTest extends baseClass {

	@Test(testName="signup",groups = {"regression"})
	public void signUp() {
	signUpPage sign=new signUpPage();
	sign.enterEmail("kathi876@gmail.com");
	sign.enterName("Name is me");
	sign.submitClick();
	}
}
