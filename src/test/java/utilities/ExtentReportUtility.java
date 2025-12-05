package utilities;
 
	 

	import com.aventstack.extentreports.ExtentReports;

	import com.aventstack.extentreports.ExtentTest;

	import com.aventstack.extentreports.reporter.ExtentSparkReporter;

	public class ExtentReportUtility {

	    static ExtentReports extent;

	    static ExtentTest test;

	    public static void initReports() {

	        ExtentSparkReporter spark = new ExtentSparkReporter("ExtentReport.html");

	        extent = new ExtentReports();

	        extent.attachReporter(spark);

	    }

	    public static ExtentTest test(String testName) {

	        test = extent.createTest(testName);

	        return test;

	    }

	    public static void flushReports() {

	        extent.flush();

	    }

	}

 