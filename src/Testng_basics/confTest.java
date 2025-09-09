package Testng_basics;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;

public class confTest {
	
	/*@BeforeMethod
	public void setUp()
	{
		System.out.println("Open the Chrome Browser");
	}

	@AfterMethod	
	public void tearDown()
	{
		System.out.println("Close the Chrome Browser");
	}*/
	
	/*@BeforeClass
	public void setUp()
	{
		System.out.println("Open the Chrome Browser");
	}

	@AfterClass
	public void tearDown()
	{
		System.out.println("Close the Chrome Browser");
	}
	*/
	
	@BeforeTest
	public void setUp()
	{
		System.out.println("Open the Chrome Browser");
	}

	@AfterTest
	public void tearDown()
	{
		System.out.println("Close the Chrome Browser");
	}



}
