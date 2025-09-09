package Testng_basics;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Groups_Example2 extends BaseTest{

	
		
	@Test(groups="sm")
	public void verifyTitle()
	{
		String actual_title = this.driver.getTitle();
		
		Assert.assertEquals(actual_title, "Facebook - log in or sign up");
		
		//Assert.assertNotEquals(actual_title, "Facebook - log in or sign up");
	}
	
	@Test(groups = {"sm","reg"})
	public void verifyUrl()
	{
		String actualUrl = this.driver.getCurrentUrl();
		
		Assert.assertEquals(actualUrl, "https://www.facebook.com/");
	}
	
	
	@Test(groups = {"sm","reg","st"})
	public void verify_homePage_text()
	{
		String expected_hp_text = "Connect with friends and the world around you on Facebook.";
		
		String actual_hp_text = this.driver.findElement(By.className("_8eso")).getText();
		
		Assert.assertEquals(actual_hp_text, expected_hp_text);
	}
	
	@Test(groups = "st")
	public void verifyForgottenPassword_text()
	{
		String fp_text = this.driver.findElement(By.linkText("Forgot password?")).getText();
		
		Assert.assertEquals(fp_text, "Forgot password?");
	}
	
	@Test(groups = "reg")
	public void verifyLoginbutton_isenable()
	{
		boolean flage = this.driver.findElement(By.name("login")).isEnabled();
		
		Assert.assertEquals(flage, true);
	}
	
	@Test(groups="sm")
	public void verify_cna_text()
	{
		String actual_cna_text = this.driver.findElement(By.partialLinkText("ate new")).getText();
		
		Assert.assertEquals(actual_cna_text, "Create new account");
	}

}
