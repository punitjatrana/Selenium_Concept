package POM;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Pagefactory {

	WebDriver driver;
	
	//constructor
	public Pagefactory(WebDriver driver) {
	    this.driver = driver;
	    PageFactory.initElements(driver, this);
	}
	
	// Locators
	@FindBy(xpath="//input[@name='username']")
	WebElement txt_username;
	
	
	@FindBy(xpath="//input[@name='password']")
	WebElement txt_pwd;
	
	
	@FindBy(xpath="//button[@type='submit']")
	WebElement btn_click;
	
	@FindBy(tagName="a")
	List<WebElement> links;
	
	// Actions Methods
	
	public void setusername(String user) {
		txt_username.sendKeys(user);
	}
	public void setPwd(String pwd) {
		txt_pwd.sendKeys(pwd);
	}
	public void btnClick() {
		btn_click.click();
	}
	
	
}
