package Grouping;

import org.testng.annotations.Test;

public class Logout_Test {

	  @Test(priority = 1, groups = {"regression"})
	  public void logoutwithemail() {
		  System.out.println("This is logout with email");
	  }
	  @Test(priority = 2, groups = {"regression"})
	  public void logoutwithfacebook() {
		  System.out.println("This is logout with facebook");
	  }
	  @Test(priority = 3, groups = {"regression"})
	  public void logoutwithinsta() {
		  System.out.println("This is logout with insta");
	  }
}
