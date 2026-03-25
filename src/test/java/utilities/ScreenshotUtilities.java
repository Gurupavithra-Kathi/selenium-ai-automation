package utilities;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import io.qameta.allure.Allure;

public class ScreenshotUtilities {
public static void captureScreenshot(WebDriver driver,String testName) throws IOException { 
TakesScreenshot ts=(TakesScreenshot) driver;
File srcfile=ts.getScreenshotAs(OutputType.FILE);
File destfile=new File(testName+"_failed.png");
FileUtils.copyFile(srcfile, destfile);
try (InputStream is = new FileInputStream(destfile)) {
    Allure.addAttachment(testName, "image/png", is, ".png");
}
}
public void captureScreenshotWebElement(WebElement ele,WebDriver driver) throws IOException { 
File srcfile=ele.getScreenshotAs(OutputType.FILE);
File destfile=new File(System.currentTimeMillis()+"_driver_failed.png");
FileUtils.copyFile(srcfile, destfile);
}
}
