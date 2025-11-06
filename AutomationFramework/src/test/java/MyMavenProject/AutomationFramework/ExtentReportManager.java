package MyMavenProject.AutomationFramework;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentReportManager implements ITestListener 
{
	public ExtentSparkReporter sparkReporter;  //UI of the report
	public ExtentReports extent;  //populate common info on the report
	public ExtentTest test; // creating test case entries in the report and update status of the test methods
	
	public void onStart(ITestContext context)
	{
		sparkReporter=new ExtentSparkReporter(System.getProperty("user.dir")+ "/reports/myreport.html");
		sparkReporter.config().setDocumentTitle("Automation Report"); //Title of Report
		sparkReporter.config().setReportName("Functional Testing"); //Nmae of the Report
		sparkReporter.config().setTheme(Theme.DARK);
		
		extent=new ExtentReports();
		extent.attachReporter(sparkReporter);
		
		extent.setSystemInfo("Computer Name", "localhost");
		extent.setSystemInfo("Environment", "QA");
		extent.setSystemInfo("Tester Name", "Ipsita Behera");
		extent.setSystemInfo("OS", "Windows11");
		extent.setSystemInfo("Browser Name", "Chrome");
		
		
		}
	
	public void onTestSuccess(ITestResult result) {
		test = extent.createTest(result.getName()); //create a new entry in the report
		test.log(Status.PASS, "Test case PASSED is: " + result.getName()); //update status to pass
		
	}
	
	public void onTestFailure(ITestResult result) {
		test = extent.createTest(result.getName()); //create a new entry in the report
		test.log(Status.FAIL, "Test case FAILURE is: " + result.getName()); //update status to fail
		test.log(Status.FAIL, "Test case FAILURE cause is: " + result.getThrowable());
}
	
	public void onTestSkipped(ITestResult result) {
		test = extent.createTest(result.getName()); //create a new entry in the report
		test.log(Status.SKIP, "Test case SKIPPED is: " + result.getName()); //update status to skip
		
		extent.flush();
	
	}
}


