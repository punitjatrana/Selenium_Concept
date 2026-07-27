package Testng_Learning;

import org.testng.Assert;
import org.testng.annotations.Test;

public class Assertions_Demo {
  @Test
  public void testTitle() {
	  String exp_title = "Opencart";
	  String act_title = "Opencart";
	  Assert.assertEquals(exp_title, act_title);
	  /*
	  if(exp_title.equals(act_title)){
		  System.out.println("test passed");
        }
	  else {
		  System.out.println("test failed");
	  }
	  */
  }
}
