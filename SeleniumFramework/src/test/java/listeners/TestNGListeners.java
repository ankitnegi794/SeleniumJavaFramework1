package listeners;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class TestNGListeners implements ITestListener{
	
	public void onTestStart(ITestResult result) {
		System.out.println("********Test started : "+result.getName());
		
	}
	public void onTestSuccess(ITestResult result) {
		System.out.println("********Test is sucessful : "+result.getName());
		
	}
	public void onTestFailure(ITestResult result) {
		System.out.println("********Test is Failed : "+result.getName());
		
	}
	public void onTestSkipped(ITestResult result) {
		System.out.println("********Test is Skipped : "+result.getName());
		
	}
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		
		//Todo
	}

	public void onStart(ITestContext context) {
		//ToDo
		
	}

	public void onFinish(ITestContext context) {
		System.out.println("********Test is completed : "+context.getName());
		
	}




}
