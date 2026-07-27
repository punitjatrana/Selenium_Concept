package listner_learn;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class Mylistner implements ITestListener {
	
	
	public void onStart(ITestContext context) { // execute only once before the executing all the test
	    System.out.println("Test Execution start.....");
	  }
	public void onTestStart(ITestResult result) {   // it execute every time before the test method 
		 System.out.println("Test start.....");
	  }

	public void onTestSuccess(ITestResult result) { // it will execute whenever my test is passed 
		 System.out.println("Test passed.....");
	  }
	
	public void onTestFailure(ITestResult result) { // it will fail whenever any test method is failed 
		System.out.println("Test failed.....");
	  }
	
	 public void onTestSkipped(ITestResult result) { // it will skip whenever any test method is skip
		 System.out.println("Test skiped.....");
		  }
	 public void onFinish(ITestContext context) { // it will execute only once all the test finshed
		 System.out.println("Test execution is completed.....");
		  }
	 
	 
}
