package Amazonautomate;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Login {

	WebDriver driver;
	
	public Login(WebDriver driver) {
		this.driver=driver;
		
	}
	
	By all=By.xpath("//i[@class='hm-icon nav-sprite']");
	By scrol=By.xpath("//div[text()='Help & Settings']");
	By clicksign = By.xpath("//a[text()='Sign in']");
	By emailField=By.xpath("//input[@id='ap_email_login']");
	By continueBtn=By.xpath("//input[@class='a-button-input']");
	By pwdField=By.xpath("//input[@autocomplete='current-password']");
	By signInBtn=By.xpath("//input[@id='signInSubmit']");
	
	public void signIn() {
		driver.findElement(all).click();
		
		
	}
	public void scrollDown() {
		JavascriptExecutor js = (JavascriptExecutor)driver;
		WebElement ed = driver.findElement(scrol);
		js.executeScript("arguments[0].scrollIntoView();", ed);
		
	}
	public void clickSignIn() {
		driver.findElement(clicksign).click();
	}
	public void enterEmail(String email) {
		
		driver.findElement(emailField).sendKeys(email);
	}
	public void clickOnCtn() {
		driver.findElement(continueBtn).click();
	}
	public void enterPwd(String password) {
		driver.findElement(pwdField).sendKeys(password);
	}
	public void clickOnsign() {
		driver.findElement(signInBtn).click();
	}
}
