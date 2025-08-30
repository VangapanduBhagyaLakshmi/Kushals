package listenersUtility;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import baseClass.BaseClassTest;
import genericUtility.JavaUtility;
public class ListenersImplementation implements ISuiteListener, ITestListener {
 public ExtentReports report;
 public ExtentTest test;
 @Override
 public void onStart(ISuite suite) {
  Reporter.log("Report Configuration", true);
    // Extent report
   JavaUtility jutil = new JavaUtility();
  String time = jutil.getSystemDateAndTimeForSS();
   ExtentSparkReporter spark = new ExtentSparkReporter("./AdvanceReport/" + time + ".html");
    spark.config().setDocumentTitle("Kushals-Application");
  spark.config().setReportName("Kushals-Application");
 spark.config().setTheme(Theme.STANDARD);
 report = new ExtentReports();
   report.attachReporter(spark);
    report.setSystemInfo("OS", "Windows 11");
     report.setSystemInfo("Browser", "Chrome");
    report.setSystemInfo("Author", "Bhagya");

	    }
	    @Override
	    public void onFinish(ISuite suite) {
	        Reporter.log("Report Backup", true);
	        report.flush();
	    }
	    @Override
    public void onTestStart(ITestResult result) {
	        String tcName = result.getMethod().getMethodName();
	        Reporter.log("---Execution of the test case " + tcName + " is started", true);
	        // Create test in report at start
	        test = report.createTest(tcName);
	    }
	    @Override
	    public void onTestSuccess(ITestResult result) {
	        String tcName = result.getMethod().getMethodName();
	        Reporter.log("---Execution of the test case " + tcName + " is success", true);

	        test.log(Status.PASS, "Test case " + tcName + " passed successfully");
	    }

	    @Override
	    public void onTestFailure(ITestResult result) {
	        JavaUtility jutil = new JavaUtility();
	        String time = jutil.getSystemDateAndTimeForSS();
	        String tcName = result.getMethod().getMethodName();

	        try {
	            // Capture screenshot as Base64
	            TakesScreenshot tks = (TakesScreenshot) BaseClassTest.sDriver;
	            String base64Screenshot = tks.getScreenshotAs(OutputType.BASE64);
	            // Attach screenshot to extent report
	            test.log(Status.FAIL, "Test case " + tcName + " failed");
	            test.log(Status.FAIL, result.getThrowable());
	            test.addScreenCaptureFromBase64String(base64Screenshot, tcName + "-" + time);
	            Reporter.log("Screenshot captured for failed test: " + tcName, true);
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }
	    @Override
 public void onTestSkipped(ITestResult result) {
 String tcName = result.getMethod().getMethodName();
     Reporter.log("--Execution of test case " + tcName + " skipped", true);
    test.log(Status.SKIP, "Test case " + tcName + " skipped");

	    }

	}
	

