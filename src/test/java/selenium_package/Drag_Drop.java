package selenium_package;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Drag_Drop {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://automationwithpiyush.vercel.app/actions.html");
		driver.manage().window().maximize();
		WebElement drag = driver.findElement(By.xpath("//div[@id='prod-laptop']"));
		WebElement drop = driver.findElement(By.xpath("//span[text()='Drop Items Here']"));
		WebElement scrol = driver.findElement(By.xpath("//span[text()='Total:']"));
		Actions act = new Actions(driver);
		act.scrollToElement(scrol);
		Thread.sleep(5000);
		act.dragAndDrop(drag, drop);
		Thread.sleep(1000);
		driver.quit();
		

	}

}
