package selenium_package;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Action_Practice {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.toolsqa.com/");
		
		WebElement tutorial = driver.findElement(By.xpath("//span[text()='Tutorials']"));
		WebElement fauto = driver.findElement(By.xpath("//span[text()='Front-End Testing Automation']"));
		tutorial.click();
		Actions act = new Actions(driver);
		//act.moveToElement(fauto).build().perform();
		act.moveToElement(fauto).perform();
		Thread.sleep(10000);
		driver.quit();
	}

}
