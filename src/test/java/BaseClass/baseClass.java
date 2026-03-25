package BaseClass;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

public class baseClass {

   @BeforeMethod(alwaysRun = true)
    @Parameters("browser") // Pass browser from TestNG XML
    public void setUp(@Optional("chrome") String browser) {
        WebDriver driver = WebDriverFactory.createDriver(browser);
        DriverFactory.setDriver(driver);
        DriverFactory.getDriver().get("https://automationexercise.com/login");
        DriverFactory.getDriver().manage().window().maximize();
    }

   @AfterMethod(alwaysRun = true)
    public void tearDown() {
        DriverFactory.removeDriver();
    }
}