package Testng_basics;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Selenium_TestNG1 extends ConfTest1 {

	@Test
	public void verifyTitle()
	{
		String actual_title = driver.getTitle();
		
		Assert.assertEquals(actual_title, "Facebook - log in or sign up");
		
		//Assert.assertNotEquals(actual_title, "Facebook - log in or sign up");
	}
	
	@Test
	public void verifyUrl()
	{
		String actualUrl = driver.getCurrentUrl();
		
		Assert.assertEquals(actualUrl, "https://www.facebook.com/");
	}
	
	
	@Test
	public void verify_homePage_text()
	{
		String expected_hp_text = "Connect with friends and the world around you on Facebook.";
		
		String actual_hp_text = driver.findElement(By.className("_8eso")).getText();
		
		Assert.assertEquals(actual_hp_text, expected_hp_text);
	}
}
