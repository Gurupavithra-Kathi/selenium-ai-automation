package utilities;

import java.io.IOException;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.ITestListener;
import org.testng.ITestResult;

import BaseClass.DriverFactory;

public class ListenersClass implements ITestListener{
    private static final Logger log = LogManager.getLogger(ListenersClass.class);

@Override
	public void onTestStart(ITestResult result) {
	log.info("Test started "+result.getName());
//		System.out.println("Test is getting stated "+result.getName());
	}
@Override
public void onTestSuccess(ITestResult result) {
	log.info("Test Success "+result.getName());

//	System.out.println("Test Success: "+result.getName());
	
}
@Override
public void onTestFailure(ITestResult result) {
	log.info("Test failed "+result.getName());

	System.out.println("capturing screeenshot");
	WebDriver driver=DriverFactory.getDriver();
//	try {
//		ScreenshotUtilities.captureScreenshot(driver,result.getName());
//	} catch (IOException e) {
//		// TODO Auto-generated catch block
//		e.printStackTrace();
//	}
}
}
