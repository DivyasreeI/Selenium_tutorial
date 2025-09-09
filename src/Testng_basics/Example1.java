package Testng_basics;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Example1 extends confTest {
	
	
	
	@Test
	public void TC_001()
	{
		System.out.println("First Test cases");
	}
	
	@Test
	public void TC_002()
	{
		System.out.println("Second Test cases");
	}
	
	@Test
	public void TC_003()
	{
		System.out.println("Third Test cases");
	}
	
	@Test
	public void TC_004()
	{
		System.out.println("Fourth Test cases");
	}
}
