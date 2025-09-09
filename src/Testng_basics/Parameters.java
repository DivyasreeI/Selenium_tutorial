package Testng_basics;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Parameters {
	
	WebDriver driver;
	
	@org.testng.annotations.Parameters("browserName")
	@BeforeTest
	public void setUp(String browserName)
	{
		if(browserName.equalsIgnoreCase("CHROME"))
		{
			driver = new ChromeDriver();
		}
		
		else if(browserName.equalsIgnoreCase("EDGE"))
		{
			driver = new EdgeDriver();
		}
		
		else if(browserName.equalsIgnoreCase("Firefox"))
		{
			driver = new FirefoxDriver();
		}
		
		else if(browserName.equalsIgnoreCase("ie"))
		{
			driver = new InternetExplorerDriver();
		}
		
		else
		{
			System.out.println("Gien browser name is wrong");
		}
		
		driver.get("https://www.fb.com");
		
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	}
	
	@Test(priority = 1)
	public void verifyTitle()
	{
		String actualTitle = driver.getTitle();
		
		Assert.assertEquals(actualTitle, "Facebook", "It is pass");
	}
	
	@Test(priority = 2)
	public void verifyUrl()
	{
		String actualUrl= driver.getCurrentUrl();
		
		Assert.assertEquals(actualUrl, "https://www.facebook.com/");
	}

	@AfterTest
	public void tearDown() throws InterruptedException
	{
		Thread.sleep(3000);
		driver.close();
	}
}
