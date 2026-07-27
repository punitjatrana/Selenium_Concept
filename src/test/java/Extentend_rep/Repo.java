package Extentend_rep;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class Repo {

	
	@Test
	public void loginFb() {
		ExtentSparkReporter spark = new ExtentSparkReporter("C:\\Users\\Admin\\eclipse-workspace\\maven-demo-project\\src\\test\\java\\Extentend_rep\\dummy.html");
		spark.config().setDocumentTitle("advance_ repo");
		spark.config().setReportName("Fb report");
		spark.config().setTheme(Theme.DARK);
		
		ExtentReports report = new ExtentReports();
		report.attachReporter(spark);
		report.setSystemInfo("Key1", "value1");
		report.setSystemInfo("key2", "value2");
		report.setSystemInfo("Key3", "value3");
		
		ExtentTest test = report.createTest("Login Fb");
		test.log(Status.PASS,"Success!!!");
		test.log(Status.FAIL,"Success!!!");
		test.log(Status.SKIP,"Success!!!");
		test.log(Status.WARNING,"Success!!!");
		test.log(Status.INFO,"Success!!!");
		
		
		
		RemoteWebDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com/login/");
		driver.quit();
		report.flush();
	}
	
}
