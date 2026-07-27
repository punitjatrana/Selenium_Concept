package Tests;

import java.io.IOException;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import Base.BaseClass;
import pages.LoginPage;

public class LoginTest extends BaseClass {

    LoginPage login;

//    @BeforeClass
//    public void start() throws IOException {
//       // setup();
//        login = new LoginPage(driver);
//    }

    @Test
   
    public void loginTest() {
        login = new LoginPage(getDriver());

        login.signIn();
        login.clickSignIn();
        login.enterEmail(prop.getProperty("email"));
        login.clickOnCtn();
        login.enterPwd(prop.getProperty("password"));
        login.clickOnsign();

        System.out.println("Login Done");
    }
    
   
}