package Dependency_Methods;

import org.testng.Assert;
import org.testng.annotations.Test;

public class Dependency {
	
  @Test(priority = 1)
  public void openapp() {
	  Assert.assertTrue(true);
  }
  
  @Test(priority = 2, dependsOnMethods = {"openapp"})
  public void login() {
	  Assert.assertTrue(true);
  }
  
  @Test(priority = 3, dependsOnMethods = {"login"})
  public void search() {
	  System.out.println("search anything");
  }
  
  @Test(priority = 4, dependsOnMethods = {"search"})
  public void advsearch() {
	  Assert.assertTrue(false);
  }
  
  @Test(priority = 5, dependsOnMethods = {"advsearch"})
  public void logout() {
	  Assert.assertTrue(true);
  
  
}
}
