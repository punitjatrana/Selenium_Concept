package selenium_package;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Double_Click {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.w3schools.com/tags/tryit.asp?filename=tryhtml5_ev_ondblclick3");
		driver.manage().window().maximize();
		driver.switchTo().frame("iframeResult");
		WebElement box1 = driver.findElement(By.id("field1"));
		WebElement box2 = driver.findElement(By.id("field2"));
		WebElement btn = driver.findElement(By.xpath("//button[text()='Copy Text']"));
		
		box1.clear();
		box1.sendKeys("Welcome");
		Actions act = new Actions(driver);
		act.doubleClick(btn).perform();
		Thread.sleep(3000);
		String text1 = box2.getAttribute("value");
		
		if(text1.equals("Welcome")) {
			System.out.println("Text copied..");
			
		}else {
			System.out.println("Text not copied..");
		}
        driver.quit();
        
	}

}
