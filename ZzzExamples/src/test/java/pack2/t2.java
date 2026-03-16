package pack2;

import org.testng.annotations.Test;

public class t2 {
	
	
	@Test(priority=0)
	public void test1() 
	{
		System.out.println("Test 1");
	}
	
	@Test(groups="0")
	public void test2() 
	{
		System.out.println("Test 2");
	}

}
