package listner_learn;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;


public class ExtendReportManager implements ITestListener{
	
	public ExtentSparkReporter sparkReporter; // UI of report
	public ExtentReports extend; // populate common info on the report
	public ExtentTest test; // creating test case entry in the report and update status of the test method
	
	public void onStart(ITestContext context) {
	    sparkReporter = new ExtentSparkReporter(System.getProperty("user.dir")+"/src/test/java/listner_learn/report.html");
		
		sparkReporter.config().setDocumentTitle("Automation Report"); // Title of report
		sparkReporter.config().setReportName("Functional Testing");   // name of the report
		sparkReporter.config().setTheme(Theme.DARK);
		extend = new ExtentReports();
		extend.attachReporter(sparkReporter);
		
		extend.setSystemInfo("Computer Name","localhost");
		extend.setSystemInfo("Environment","QA");
		extend.setSystemInfo("Tester Name","Nexon_emp");
		extend.setSystemInfo("Computer Name","localhost");
		extend.setSystemInfo("os","window");
		extend.setSystemInfo("Browser name","chrome");
		
		
	}
	
	public void onTestSuccess(ITestResult result) {
		test = extend.createTest(result.getName()); // create a new entry in the report
		test.log(Status.PASS, "Test Case is PASSED is: " + result.getName());
	}
	
	public void onTestFailure(ITestResult result) {
		test = extend.createTest(result.getName()); 
		test.log(Status.FAIL, "Test case is failed is: " + result.getName());
		test.log(Status.FAIL, "Test case failed cause is: " + result.getThrowable());
		
	}
	
	@Override
	public void onTestSkipped(ITestResult result) {
	    test = extend.createTest(result.getName());
	    test.log(Status.SKIP, "Test Case SKIPPED is: " + result.getName());
	}
	
	public void onFinish(ITestContext context) {
		extend.flush();
	}
	

}
