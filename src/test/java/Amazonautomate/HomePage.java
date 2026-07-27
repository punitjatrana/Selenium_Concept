package Amazonautomate;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class HomePage {

	WebDriver driver;
	
	public HomePage(WebDriver driver) {
		this.driver=driver;
	}
		By searchField=By.xpath("//input[@id='twotabsearchtextbox']");
		By searchBtn=By.xpath("//input[@id='nav-search-submit-button']");
		By Brand=By.xpath("//span[text()='Apple']"); 
		By Capacity=By.xpath("//span[text()='128 GB']");
		By logoutBtn=By.xpath("//span[text()='Hello, Punit']");
		By signout=By.xpath("//button[text()='Sign Out']");
		
		
		public void searchBox(String product) {

			
			/*
			 * if (product == null || product.trim().isEmpty()) { throw new
			 * RuntimeException("❌ Product value is NULL or EMPTY. Check config.properties file."
			 * ); }
			 */
			 

		    System.out.println("Searching for product: " + product);

		    driver.findElement(searchField).sendKeys(product);
		    driver.findElement(searchBtn).click();
		}
		
		/*
		 * public void searchBox(String product) {
		 * 
		 * driver.findElement(searchField).sendKeys(product);
		 * driver.findElement(searchBtn).click(); }
		 */
		public void SelectItem() {
			driver.findElement(Brand).click();
			driver.findElement(Capacity).click();
		}
		
		public void logOut() {
			WebElement sign = driver.findElement(logoutBtn);
			Actions actions = new Actions(driver);
			actions.moveToElement(sign).perform();
			driver.findElement(signout).click();
		}
	
}
