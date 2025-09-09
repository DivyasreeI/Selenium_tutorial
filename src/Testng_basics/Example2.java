package Testng_basics;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Example2 extends confTest {
	

	
	@Test
	public void TC_005()
	{
		System.out.println("5th Test cases");
	}
	
	@Test
	public void TC_006()
	{
		System.out.println("6th Test cases");
	}
	
	@Test
	public void TC_007()
	{
		System.out.println("7th Test cases");
	}
	
	@Test
	public void TC_008()
	{
		System.out.println("8th Test cases");
	}
}
