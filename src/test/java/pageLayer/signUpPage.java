package pageLayer;

import org.openqa.selenium.By;

import BaseClass.DriverFactory;

public class signUpPage {
	
By name=By.xpath("//input[@data-qa='signup-name']");
By email=By.xpath("//input[@data-qa='signup-email']");
By signupbtn=By.xpath("//button[@data-qa='signup-button']");
public  void enterName(String text) {
	DriverFactory.getDriver().findElement(name).sendKeys(text);
}
public void enterEmail(String text){
	DriverFactory.getDriver().findElement(email).sendKeys(text);
}
public  void submitClick() {
	DriverFactory.getDriver().findElement(signupbtn).click();
}
}
