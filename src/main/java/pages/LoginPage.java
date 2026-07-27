package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {
 WebDriver driver;
	//constructor
 public LoginPage(WebDriver driver){
	 this.driver= driver;
	 PageFactory.initElements(driver, this);
 }
 
 //Locator
 
 @FindBy(id="nav-hamburger-menu")
 WebElement icon;
 @FindBy(xpath="//div[text()='Help & Settings']")
 WebElement scroll;
 @FindBy(xpath="//section[@aria-labelledby='Help & Settings']//a[text()='Sign in']")
 WebElement clicksignin;
 @FindBy(xpath="//input[@id='ap_email_login']")
 WebElement emailField;
 @FindBy(xpath="//input[@class='a-button-input']")
 WebElement continueBtn;
 @FindBy(xpath="//input[@autocomplete='current-password']")
 WebElement pwdField;
 @FindBy(xpath="//input[@id='signInSubmit']")
 WebElement signInBtn;
 
 
//Actions method
 public void signIn() {

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

	    // wait for page load
	    wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("nav-logo")));

	    // 🔥 handle popup (important for Firefox)
	    try {
	        WebElement continueBtn = wait.until(
	            ExpectedConditions.elementToBeClickable(
	                By.xpath("//input[@data-action-type='DISMISS']")
	            )
	        );
	        continueBtn.click();
	    } catch (Exception e) {
	        // ignore
	    }

	    // wait for hamburger menu
	    WebElement menu = wait.until(
	        ExpectedConditions.elementToBeClickable(By.id("nav-hamburger-menu"))
	    );

	    // click normally first
	    try {
	        menu.click();
	    } catch (Exception e) {
	        // fallback to JS click
	        JavascriptExecutor js = (JavascriptExecutor) driver;
	        js.executeScript("arguments[0].click();", menu);
	    }

	    // 🔥 wait for ANY menu item (not container)
	    wait.until(ExpectedConditions.visibilityOfElementLocated(
	        By.xpath("//a[text()='Sign in']")
	    ));
	}
 
// public void scrollDown(){
//	 JavascriptExecutor js = (JavascriptExecutor) driver;
//	    js.executeScript("arguments[0].scrollIntoView();", scroll);
// }
 
 public void clickSignIn() {
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

	    WebElement signIn = wait.until(
	        ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[text()='Sign in']"))
	    );

	    // scroll into view
	    ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", signIn);

	    // wait clickable
	    wait.until(ExpectedConditions.elementToBeClickable(signIn));

	    try {
	        signIn.click();
	    } catch (Exception e) {
	        // fallback JS click
	        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", signIn);
	    }
	}
 
 public void enterEmail(String email) {
		
		emailField.sendKeys(email);
	}
 
 public void clickOnCtn() {
		continueBtn.click();
	}
 
 public void enterPwd(String password) {
		pwdField.sendKeys(password);
	}
 
 public void clickOnsign() {
		signInBtn.click();
		
		 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

		    // Wait until home page loads (Hello text appears)
		    wait.until(ExpectedConditions.visibilityOfElementLocated(
		        By.xpath("//span[contains(text(),'Hello')]")));
	}
 
}
