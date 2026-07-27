package Grouping;

import org.testng.annotations.Test;

public class Login_Test {
  @Test(priority = 1, groups = {"sanity"})
  public void loginwithemail() {
	  System.out.println("This is login with email");
  }
  @Test(priority = 2, groups = {"sanity"})
  public void loginwithfacebook() {
	  System.out.println("This is login with facebook");
  }
  @Test(priority = 3, groups = {"sanity"})
  public void loginwithinsta() {
	  System.out.println("This is login with insta");
  }
  
}
