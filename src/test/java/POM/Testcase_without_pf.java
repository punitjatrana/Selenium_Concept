package POM;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Testcase_without_pf {
	
	WebDriver driver;
	@BeforeClass
	void setup() throws InterruptedException {
		driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		Thread.sleep(1000);
		driver.manage().window().maximize();
	    
		
	}
	
	@Test
	void testLogin() {
		Page_Object po= new Page_Object(driver);
		po.setUsername("Admin");
		po.setPwd("admin123");
		po.clickBtn();
	}

	@AfterClass
	void tearDown() {
		driver.quit();
	}
	
	
}
