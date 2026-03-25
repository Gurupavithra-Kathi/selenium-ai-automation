package utilities;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class WebzDriverUtilities {
public void AcceptAlert(WebDriver driver) {
	driver.switchTo().alert().accept();;
}
public void DismissAlert(WebDriver driver) {
	driver.switchTo().alert().dismiss();
}
public void InputAlert(WebDriver driver,String inputdata) {
	driver.switchTo().alert().sendKeys(inputdata);
}
public void switchToIframeById(WebDriver driver,int frameid) {
	driver.switchTo().frame(frameid);
}
public void switchToIframeByName(WebDriver driver,String framename) {
	driver.switchTo().frame(framename);
}
public void handleDropDown(WebDriver driver,WebElement dropdown,int eleId) {
	Select sel=new Select(dropdown);
	sel.selectByIndex(eleId);
}
public void handleDropDown(WebDriver driver,WebElement dropdown,String name) {
	Select sel=new Select(dropdown);
	sel.selectByVisibleText(name);
}
}
