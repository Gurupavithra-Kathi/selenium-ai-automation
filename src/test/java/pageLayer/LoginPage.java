package pageLayer;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import BaseClass.DriverFactory;

public class LoginPage {
	
By userEmail=By.xpath("//input[@data-qa='login-email']");
By pwd=By.xpath("//input[@data-qa='login-password']");
By loginbtn=By.xpath("//button[@data-qa='login-button']");
public void enterUsername(String usernameText) {
	DriverFactory.getDriver().findElement(userEmail).sendKeys(usernameText);
}
public void enterPassword(String userpwd) {
	DriverFactory.getDriver().findElement(pwd).sendKeys(userpwd);
}
public void loginClick() {
	DriverFactory.getDriver().findElement(loginbtn).click();
}
}
