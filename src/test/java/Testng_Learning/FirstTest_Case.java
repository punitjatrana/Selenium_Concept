package Testng_Learning;

import org.testng.annotations.Test;

//open appln
//login appln
//logout appln
public class FirstTest_Case {

	@Test
	void openApp() {
		System.out.println("open the appln");
	}
	@Test
	void Login() {
		System.out.println("Login the appln");
	}
	@Test
	void Logout() {
		System.out.println("Logout the appln");
	}
}
