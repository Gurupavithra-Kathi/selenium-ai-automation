package pageLayer;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import BaseClass.DriverFactory;

public class productsPage {

	By product=By.xpath("//button[@class='btn btn-default cart']");
	By verifyProduct=By.xpath("//a[@href='/product_details/1']");
	By viewcartbtn=By.xpath("//a[@href='/view_cart']");
	public void clickAddToCart() {
		DriverFactory.getDriver().findElement(product).click();
		
	}
	public String validateProduct() {
		 return DriverFactory.getDriver().findElement(verifyProduct).getText();

	}
	public void navigateCart() {
		DriverFactory.getDriver().findElement(viewcartbtn).click();
	}
}
