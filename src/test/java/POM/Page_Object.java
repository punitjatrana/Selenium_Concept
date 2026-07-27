package POM;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Page_Object {
WebDriver driver;

//Constructor
Page_Object(WebDriver driver){
	this.driver= driver;
}
//Locators
By user_name=By.xpath("//input[@name='username']");
By txt_pwd=By.xpath("//input[@name='password']");
By btn_click=By.xpath("//button[@type='submit']");


// Action Methods
public void setUsername(String user) {
	driver.findElement(user_name).sendKeys(user);
}

public void setPwd(String pwd) {
	driver.findElement(txt_pwd).sendKeys(pwd);
}

public void clickBtn() {
	driver.findElement(btn_click).click();
}
}
