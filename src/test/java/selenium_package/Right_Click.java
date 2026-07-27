package selenium_package;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Right_Click {

	public static void main(String[] args) throws InterruptedException {
	WebDriver driver = new ChromeDriver();
	driver.get("https://swisnl.github.io/jQuery-contextMenu/demo.html");
	driver.manage().window().maximize();
	WebElement button = driver.findElement(By.xpath("//span[text()='right click me']"));
	Actions act = new Actions(driver);
	// perform right click
	act.contextClick(button).perform();
	//click on copy
	driver.findElement(By.xpath("//span[text()='Copy']")).click();
	Thread.sleep(3000);
	driver.switchTo().alert().accept();
	Thread.sleep(5000);
	driver.quit();
	
	

	}

}
