package tests;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

import BaseClass.DriverFactory;
import BaseClass.baseClass;
import io.opentelemetry.api.logs.Logger;
import pageLayer.RegistrationPage;
import pageLayer.signUpPage;
import utilities.LoggerUtil;

public class RegistrationTests extends baseClass {
//    private static final Logger log = LoggerUtil.getLogger(RegistrationTests.class);

	
	@Test(groups={"sanity","regression"})
	public void testRegsiration() throws InterruptedException {
	
RegistrationPage reg=new RegistrationPage();
signUpPage sign=new signUpPage();
sign.enterEmail("kathi876@gmail.com");
sign.enterName("Name is me");
sign.submitClick();
reg.enterAddress("bnglt");
reg.enterCity("tpt");
reg.enterMobileNO("9898898");
reg.enterZipcode("765678");
reg.clickSubmit();
}
	
	
}
