package Testng_Learning;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import org.testng.annotations.Test;

//open orangehrm application
// logo page
//login page
// quit the page
public class Orange_Hrm {
	  WebDriver driver;
	@Test(priority = 1)
	public void openAppln() throws InterruptedException {
	     driver = new ChromeDriver();
	    
	    driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	    
	    Thread.sleep(2000);  
	    
	    driver.manage().window().maximize();
	}
	@Test(priority = 2)
	void login() throws InterruptedException {
		driver.findElement(By.xpath("//input[@name='username']")).sendKeys("Admin");
		driver.findElement(By.xpath("//input[@name='password']")).sendKeys("admin123");
		Thread.sleep(2000);
		
	}
	@Test(priority = 3)
	void logout() {
		driver.quit();
		
	}
}
