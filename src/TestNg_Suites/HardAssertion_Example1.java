package TestNg_Suites;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class HardAssertion_Example1 extends ConfTest1 
{
	
	
	@Test
	public void verifyTitle()
	{
		String actual_Res = driver.getTitle();
		
		//Assert.assertEquals(actual_Res, "Facebook");
		
		Assert.assertNotEquals(actual_Res, "Facebook");
	}
	
	
	@Test
	public void verifyLoginbtn_isenable()
	{
		boolean actual_res = driver.findElement(By.name("login")).isEnabled();
		
		//Assert.assertEquals(actual_res, false);
		
		//Assert.assertTrue(actual_res);
		
		Assert.assertFalse(actual_res);
	}
	
	@Test
	public void verifyLoginbtn_txt()
	{
		String actul_res = driver.findElement(By.name("login")).getText();
		
		//Assert.assertNull(actul_res);
		
		Assert.assertNotNull(actul_res);
	}
	
	@Test
	public void verifyArrayText()
	{
		String st1[] = {"Java","Selenium","API"};
		
		String st2[] = {"Java","API","Selenium"};
		
		
		//Assert.assertEquals(st1,st2);
		
		Assert.assertEqualsNoOrder(st1, st2, "Comparing two arrays");
	}
	
	@Test
	public void verifyList1()
	{
		List<String> actual_list = new ArrayList<String>();
		
		actual_list.add("Java");
		
		actual_list.add("Selenium");
		
		actual_list.add("API");
		
		List<String> expected_list = new ArrayList<String>();
		

		expected_list.add("Java");
		
		expected_list.add("API");
		
		expected_list.add("Selenium");
		
		
		Assert.assertEqualsNoOrder(actual_list, expected_list);

		
	}
}
