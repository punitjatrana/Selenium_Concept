package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LogoutPage {
	
WebDriver driver;
	
	public LogoutPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//span[contains(text(),'Hello')]")
	WebElement logoutBtn;
	
	@FindBy(xpath="//span[text()='Sign Out']")
	WebElement signout;
	
	public void logOut() {

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

	    // hover on account
	    WebElement account = wait.until(
	        ExpectedConditions.visibilityOfElementLocated(
	            By.id("nav-link-accountList")
	        )
	    );

	    Actions actions = new Actions(driver);
	    actions.moveToElement(account).perform();

	    // wait for sign out (use stable locator)
	    WebElement signOutBtn = wait.until(
	        ExpectedConditions.elementToBeClickable(
	            By.xpath("//span[text()='Sign Out' or text()='Sign out']")
	        )
	    );

	    signOutBtn.click();

	    System.out.println("Logout Done");
	}

	
}
