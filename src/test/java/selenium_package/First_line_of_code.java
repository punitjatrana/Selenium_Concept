package selenium_package;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class First_line_of_code {
	public static void main(String args[]) throws InterruptedException {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://automationwithpiyush.vercel.app/elements.html");
	WebElement nm = driver.findElement(By.id("name"));
	nm.sendKeys("John");
	 
	WebElement em = driver.findElement(By.id("email"));
			em.sendKeys("John@gmail.com");
			WebElement bt = driver.findElement(By.xpath("//input[@value='female']"));
			bt.click();
	
	Thread.sleep(10000);

	driver.quit();

}
}