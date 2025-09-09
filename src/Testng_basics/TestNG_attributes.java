package Testng_basics;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class TestNG_attributes {
	
WebDriver driver;
	
	@BeforeTest
	public void setUp()
	{
		driver = new ChromeDriver();
		driver.get("https://www.facebook.com");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	}
	
	
	@Test(priority = 1)
	public void verifyTitle()
	{
		//String actual_Title = driver.getTitle();
		
		Assert.assertEquals(driver.getTitle(), "Facebook - log in or sign up");
	}
	
	@Test(priority = 3, enabled = false)
	public void verifyUrl()
	{
		Assert.assertEquals(driver.getCurrentUrl(), "https://www.facebook.com/");
	}
	
	@Test(priority = 4, description = "test the homepage text")
	public void verifyHomepageText()
	{
		String actual_home_page_text = driver.findElement(By.cssSelector("._8eso")).getText();
		
		Assert.assertEquals(actual_home_page_text, "Connect with friends and the world around you on Facebook.");
	}
	
	
	@Test(priority = 6)
	public void verifyForgottenPassword()
	{
		String actual_fp_text = driver.findElement(By.partialLinkText("Forgot passw")).getText();
		
		Assert.assertEquals(actual_fp_text, "Forgot password");
	}
	
	@Test(priority = 2, invocationCount = 3 )
	public void verifyFacebook_logo()
	{
		boolean flag = driver.findElement(By.cssSelector("._8ice img")).isDisplayed();
		
		Assert.assertTrue(flag);
	}

	
	@Test(priority = 5, dependsOnMethods = {"verifyTitle","verifyFacebook_logo"}, alwaysRun = true)
	public void verifyLoginbtn()
	{
		WebElement loginbtn = driver.findElement(By.name("login"));
		
		SoftAssert soft = new SoftAssert();
		
		soft.assertEquals(loginbtn.isEnabled(), true);
		
		soft.assertEquals(loginbtn.isDisplayed(), true);
		
		soft.assertEquals(loginbtn.getText(), "Log In");
		
		soft.assertEquals(loginbtn.getCssValue("font-size"), "20px");
		
		soft.assertAll();
	}
	
	@Test(priority = 7)
	public void verifyCreatenewaccount()
	{
		String actual_cna_text = driver.findElement(By.linkText("Create new account")).getText();
		
		Assert.assertEquals(actual_cna_text, "Create new account");
	}
	
	@AfterTest
	public void tearDown()
	{
		driver.close();
	}
}
