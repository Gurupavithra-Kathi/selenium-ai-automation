package utilities;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitUtils {
public void implicitWait(WebDriver driver,int impWait) {
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(impWait));
}
public void WaitForVisibility(int explicitWait,WebDriver driver,WebElement ele) {
	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(explicitWait));
	wait.until(ExpectedConditions.visibilityOf(ele));
}
public void WaitForClickable(int explicitWait,WebDriver driver,WebElement ele) {
	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(explicitWait));
	wait.until(ExpectedConditions.elementToBeClickable(ele));
}
}
