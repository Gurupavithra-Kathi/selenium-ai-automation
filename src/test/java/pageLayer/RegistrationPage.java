package pageLayer;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import BaseClass.DriverFactory;

public class RegistrationPage {
	
	 WebDriverWait wait;
	
 private By Address=By.id("address1");
private By city=By.id("city");
private By zipcode=By.id("zipcode");
private By mobileNo=By.id("mobile_number");
private By state=By.id("state");

public void enterAddress(String text) throws InterruptedException {
	
	
	Thread.sleep(200);
	wait=new WebDriverWait(DriverFactory.getDriver(),Duration.ofSeconds(10));
//	driver.findElement(Address).sendKeys(text);
	wait.until(ExpectedConditions.presenceOfElementLocated(Address)).sendKeys(text);;
}
public void enterCity(String text) {
	DriverFactory.getDriver().findElement(city).sendKeys(text);
}
public void enterZipcode(String text) {
	DriverFactory.getDriver().findElement(zipcode).sendKeys(text);
}
public void enterMobileNO(String text) {
	DriverFactory.getDriver().findElement(mobileNo).sendKeys(text);
}
public void clickSubmit() {
//	driver.findElement().click();
}
	
}
