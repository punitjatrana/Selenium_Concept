package Testng_Learning;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class JavascriptExecut_Demo {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		// passing text into inputbox - alternate of sendkeys()
		WebElement inputbox=driver.findElement(By.xpath("//input[@id='name']"));	
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("arguments[0].setAttribute('value','punit')", inputbox);
		
		//Clicking on element - alternate of click()
		WebElement radiobtn=driver.findElement(By.xpath("//input[@id='male']"));
		js.executeScript("arguments[0].click()", radiobtn);
		
		//(1) scroll the page by pixel number
//		js.executeScript("window.scrollBy(0,700)", "");
//		System.out.println(js.executeScript("return window.pageYOffset;"));
		
		//(2) scroll the page to a particular element
//		WebElement el = driver.findElement(By.xpath("//h2[text()='Pagination Web Table']"));
//		js.executeScript("arguments[0].scrollIntoView();", el);
//		System.out.println(js.executeScript("return window.pageYOffset;"));
		
		//(3) scroll the page to end of the page
//		js.executeScript("window.scrollBy(0,document.body.scrollHeight)");
//		System.out.println(js.executeScript("return window.pageYOffset;"));
//		Thread.sleep(2000);
//		//scroll upto initial position
//		js.executeScript("window.scrollBy(0,-document.body.scrollHeight)");
		
		// zoom in and zoom out the page
		Thread.sleep(3000);
		js.executeScript("document.body.style.zoom='50%'");
		Thread.sleep(3000);
		driver.quit();
		
	

	}

}
