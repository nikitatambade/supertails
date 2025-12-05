package utilities;
 
	import com.aventstack.extentreports.ExtentReports;

	import com.aventstack.extentreports.ExtentTest;

	import com.aventstack.extentreports.Status;

	import com.aventstack.extentreports.reporter.ExtentSparkReporter;

	import org.openqa.selenium.OutputType;

	import org.openqa.selenium.TakesScreenshot;

	import org.openqa.selenium.WebDriver;

	import org.testng.ITestContext;

	import org.testng.ITestListener;

	import org.testng.ITestResult;

	import base.BaseTest;

	import java.io.File;

	import java.io.IOException;

	import java.nio.file.Files;
 
	public class TestListener extends BaseTest implements ITestListener {
 
	    public static ExtentReports extent;

	    public static ExtentTest test;
 
	    @Override

	    public void onStart(ITestContext context) {

	        ExtentSparkReporter reporter = new ExtentSparkReporter("test-output/ExtentReport.html");

	        reporter.config().setReportName("Supertails Automation Report");

	        reporter.config().setDocumentTitle("Automation Test Results");
 
	        extent = new ExtentReports();

	        extent.attachReporter(reporter);

	        extent.setSystemInfo("Tester", "Dhananjay");

	        extent.setSystemInfo("Browser", "Chrome");

	    }
 
	    @Override

	    public void onTestStart(ITestResult result) {

	        test = extent.createTest(result.getMethod().getMethodName());

	    }
 
	    @Override

	    public void onTestSuccess(ITestResult result) {

	        test.log(Status.PASS, "Test Passed");

	    }
 
	    @Override

	    public void onTestFailure(ITestResult result) {

	        test.log(Status.FAIL, "Test Failed: " + result.getThrowable());
 
	        // Take Screenshot

	        WebDriver driver = BaseTest.driver; // Use driver from BaseTest

	        File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

	        String path = "test-output/screenshots/" + result.getMethod().getMethodName() + ".png";

	        try {

	            Files.createDirectories(new File("test-output/screenshots/").toPath());

	            Files.copy(src.toPath(), new File(path).toPath());

	            test.addScreenCaptureFromPath(path);

	        } catch (IOException e) {

	            e.printStackTrace();

	        }

	    }
 
	    @Override

	    public void onTestSkipped(ITestResult result) {

	        test.log(Status.SKIP, "Test Skipped: " + result.getThrowable());

	    }
 
	    @Override

	    public void onFinish(ITestContext context) {

	        extent.flush();

	    }

	}
 
 
 