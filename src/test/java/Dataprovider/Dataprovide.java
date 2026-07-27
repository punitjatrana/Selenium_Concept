package Dataprovider;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class Dataprovide {

	WebDriver driver;
	@BeforeClass
	void setup() {
		 driver = new ChromeDriver();
		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		 
	}
	
	@Test(dataProvider="dp")
	void loginTest(String username, String pwd) {
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//input[@name='username']")).sendKeys(username);
		driver.findElement(By.xpath("//input[@name='password']")).sendKeys(pwd);
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		
		
	}
	@AfterClass
	void teardown(){
		driver.quit();
	}
//	@DataProvider(name="dp")
//	Object[][] loginData(){
//	Object data[][]={
//		{"pfji@gmail.com","jfdifj"},
//		{"pfji@gmail.com","jfdifj"},
//		{"pfji@gmail.com","jfdifj"},
//		{"Admin","admin123"},
//	};	
//	return data;
//	}
	
	@DataProvider(name="dp", indices= {0,1}) // indices is used to run only 1,2 data
	Object[][] loginData(){
	Object data[][]={
		{"pfji@gmail.com","jfdifj"},
		{"pfji@gmail.com","jfdifj"},
		{"pfji@gmail.com","jfdifj"},
		{"Admin","admin123"},
	};
	return data;
	}
	
}
