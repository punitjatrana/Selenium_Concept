package Amazonautomate;

import java.io.IOException;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class AmazonTest extends Browserlaunch {
	Login login;
	HomePage page;
	
	
	
	@BeforeMethod
	public void start() throws IOException {
		setup();
		login = new Login(driver);
		page = new HomePage(driver);
		
	}
	@Test
	public void ValidLoginPage() {
		login.signIn();
		login.scrollDown();
		login.clickSignIn();
		login.enterEmail(prop.getProperty("email"));
		login.clickOnCtn();
		login.enterPwd(prop.getProperty("password"));
		login.clickOnsign();
		page.searchBox(prop.getProperty("product"));
		page.SelectItem();
		page.logOut();
		
	}
	@AfterMethod
	public void close() {
		tearDown();
	}

}
