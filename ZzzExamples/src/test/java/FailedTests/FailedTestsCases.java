package FailedTests;

import java.util.ArrayList;
import java.util.List;

import org.testng.TestNG;
import org.testng.annotations.Test;

public class FailedTestsCases {
	
	
	@Test
	public void ft() {
		
		TestNG runner = new TestNG();		
		List<String> L = new ArrayList<String>();
		L.add("C:\\Eclipse\\ZzzExamples\\test-output\\testng-failed.xml");
		runner.setTestSuites(L);
		runner.run();
		
	}

	
	
	
	
	
	
	
	
	
	
	
	
}
