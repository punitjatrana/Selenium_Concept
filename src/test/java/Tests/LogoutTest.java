package Tests;

import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;

import Base.BaseClass;
import pages.LogoutPage;

public class LogoutTest extends BaseClass {

    LogoutPage logout;

    @Test(dependsOnMethods = "Tests.SearchTest.searchTest")
   // @Test(priority = 3)
    
    public void logoutTest() throws InterruptedException {
        logout = new LogoutPage(getDriver());
        logout.logOut();

        System.out.println("Logout Done");
    }

//    @AfterClass
//    public void close() {
//        tearDown();
//    }
}