package pack3;

import org.testng.Assert;
import org.testng.annotations.Test;

public class t3 {

	
	/*
	 
	 Example for IRetryAnalyzer Listener, after implementing it
	 and overrding it in a sperate class, u have to use mention it above the class like a attribute
	 
	 In Realtime since we have lots of methods we can't mention in all methods
	 So we automating it, 
	 
	 Steps to automate has been shown in notes 4th way
	 
	@Test(retryAnalyzer=FailedTests.failedtestlistenerexample.class)
	public void test() 
	{
		Assert.assertEquals(false, true);
	}
	 */
	
	
	
	
	
	
	
	@Test
	public void test() 
	{
		Assert.assertEquals(false, true);
	}
	
	
	
	
	
}
