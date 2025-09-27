package practice;

import org.testng.annotations.Test;

public class prop {
	@Test(priority = 0)
	public  void a()
	{
		System.out.println("a");
	}
	@Test(priority = -1)
	public  void b()
	{
		System.out.println("b");
	}
	@Test 
	public  void c()
	{
	System.out.println("c");	
	}
	@Test (priority = 1)
	public  void d()
	{
	System.out.println("d");	
	}

}
