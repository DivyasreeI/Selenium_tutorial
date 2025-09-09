package Testng_basics;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Taking_Screenshot_failed_testcases {
	
	WebDriver driver ;
	
	@BeforeTest
	public void setUp()
	{
		driver = new ChromeDriver();
		
		driver.get("https://www.fb.com");
		
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
	
	}
	
	@AfterTest
	public void tearDown()
	{
		driver.close();
	}
	
	
	@Test(priority = 1)
	public void verifyTitle()
	{
		Assert.assertEquals(driver.getTitle(), "Facebook");
	}
	
	@Test(priority = 2)
	public void verifyUrl()
	{
		Assert.assertEquals(driver.getCurrentUrl(), "https://www.facebook.com/");
	}
	
	@Test(priority = 3)
	public void verifyHomepageText()
	{
		String actual_homepage_text = driver.findElement(By.cssSelector("._8eso")).getText();
		
		Assert.assertEquals(actual_homepage_text, "Connect with friends and the world around you on Facebook.");
	}
	
	@AfterMethod
	public void take_screenshot(ITestResult res) throws IOException
	{
		
		if(res.getStatus() == ITestResult.FAILURE)
		{
			File src = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
			
			FileHandler.copy(src, new File(".\\Failed_Screenshot\\File"+System.currentTimeMillis()+".png"));
		}
		
	}
}
