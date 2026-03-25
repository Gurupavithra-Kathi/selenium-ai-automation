package tests;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import BaseClass.DriverFactory;
import BaseClass.baseClass;
import pageLayer.productsPage;

public class AddToCartTest extends baseClass {

	@Test(groups = "regression")
	public void addToCart() throws InterruptedException {
		
     
        productsPage product=new productsPage();
        DriverFactory.getDriver().get("https://automationexercise.com/product_details/1");
		product.clickAddToCart();
	product.navigateCart();
	Thread.sleep(200);
		System.out.println(DriverFactory.getDriver().getCurrentUrl());
		String str=product.validateProduct();
		
		}
}
