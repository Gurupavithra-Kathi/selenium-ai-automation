package utilities;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

//public class ExtentReport implements ITestListener {
//	public ExtentSparkReporter spark;
////UI control,Generates the HTML report,Controls look & feel
//	public ExtentReports extent;
//	//common info-browser,os ,env name populated to report
//	//Central engine that manages everything,Collects all test data,Decides when to write to report file
//	public ExtentTest test;
//	//Represents one test case,Stores logs, steps, status
//	//create test case entries in report and update the sttatus in report
//	
//	public void onStart() {
//		//on start of test case-update ui of report and common information
//		spark=new ExtentSparkReporter(System.getProperty("user.dir")+"/reports/myReport.html");
////		set common information
//		spark.config().setDocumentTitle("Document Title-Extent Report");
//		spark.config().setReportName("Report Name-Extent Report");
//		spark.config().setTheme(Theme.DARK);
//		extent=new ExtentReports();
//		//attach extent to spark-ataches common info to spark
//		
//		extent.attachReporter(spark);
//		extent.setSystemInfo("Tester Name", "Gurupavithra");
//		extent.setSystemInfo("OS Name", "Windows");
//	}
//	public void onTestSuccess(ITestResult result) {
//		test=extent.createTest(result.getName());
//		test.log(Status.PASS, "TEST PASSED "+result.getName());
//	}
//	public void onTestFailure(ITestResult result) {
//		test=extent.createTest(result.getName());
//		test.log(Status.FAIL, "TEST FAILED "+result.getName()+"error -"+result.getThrowable());
//	}
//	public void onTestSkipped(ITestResult result) {
//		test=extent.createTest(result.getName());
//		test.log(Status.SKIP,"TEST SKIPPED "+result.getName());
//	}
//	public void onFinish() {
//		extent.flush();
//// The flush() method instructs the ExtentReports instance to write all the test information, logs, and screenshots gathered during the test session to the specified output destination 
//	}
//	
//}
public class ExtentReport implements ITestListener {

    public ExtentSparkReporter spark;
    public ExtentReports extent;
    public ExtentTest test;

    @Override
    public void onStart(ITestContext context) {
        spark = new ExtentSparkReporter(System.getProperty("user.dir") + "/reports/myReport.html");

        spark.config().setDocumentTitle("Extent Report");
        spark.config().setReportName("Automation Report");
        spark.config().setTheme(Theme.DARK);

        extent = new ExtentReports();
        extent.attachReporter(spark);

        extent.setSystemInfo("Tester Name", "Gurupavithra");
        extent.setSystemInfo("OS Name", "Windows");
    }

    @Override
    public void onTestStart(ITestResult result) {
        test = extent.createTest(result.getName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        test.log(Status.PASS, "TEST PASSED " + result.getName());
    }

    @Override
    public void onTestFailure(ITestResult result) {
        test.log(Status.FAIL, "TEST FAILED " + result.getName() + " error - " + result.getThrowable());
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        test.log(Status.SKIP, "TEST SKIPPED " + result.getName());
    }

    @Override
    public void onFinish(ITestContext context) {
        extent.flush();
    }
}
