 package Testng_Learning;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Autosuggest {
	public static void main(String args[]) throws InterruptedException {

	WebDriver driver = new ChromeDriver();
	driver.get("https://www.google.com/");
	driver.manage().window().maximize();
	driver.findElement(By.xpath("//textarea[@id='APjFqb']")).sendKeys("bangalore");
	Thread.sleep(3000);
	List<WebElement> lst = driver.findElements(By.xpath("//div[@jsname='erkvQe']//ul[@class='G43f7e']//li"));
	int count=lst.size();
	System.out.println(count);
	lst.get(count-5).click();
	Thread.sleep(2000);
	driver.findElement(By.xpath("//div[@class='recaptcha-checkbox-border']")).click();
	Thread.sleep(3000);
	driver.quit();
	}

}
