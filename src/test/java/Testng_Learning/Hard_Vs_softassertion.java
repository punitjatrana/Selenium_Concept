package Testng_Learning;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class Hard_Vs_softassertion {

	
	
	/*
	 @Test
	 public void hardassertion() {
		System.out.println("testng");
		System.out.println("testng");
		Assert.assertEquals(1, 2);
		System.out.println("testng");
		System.out.println("testng");

	}*/
	@Test
	public void softassertion() {
		System.out.println("testng");
		System.out.println("testng");
		SoftAssert sa = new SoftAssert(); // create object of SoftAssert
		
		sa.assertEquals(1, 2);
		
		System.out.println("testng");
		System.out.println("testng");
		
		sa.assertAll();  // Mandatory
	}

}
