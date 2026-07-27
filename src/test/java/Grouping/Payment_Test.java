package Grouping;

import org.testng.annotations.Test;

public class Payment_Test {
  
  @Test(priority = 1, groups = {"sanity", "regression" , "functional"})
  public void paymentwithupi() {
	  System.out.println("Payment done by Upi");
  }
  @Test(priority = 2, groups = {"sanity", "regression" , "functional"})
  public void paymentbywhatsapp() {
	  System.out.println("Payment done by whatsapp");
  }
}
