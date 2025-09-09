package Testng_basics;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Selenium_TestNG2 extends ConfTest1{
	
	
	@Test
	public void verifyForgottenPassword_text()
	{
		String fp_text = driver.findElement(By.linkText("Forgot password?")).getText();
		
		Assert.assertEquals(fp_text, "Forgot password?");
	}
	
	@Test
	public void verifyLoginbutton_isenable()
	{
		boolean flage = driver.findElement(By.name("login")).isEnabled();
		
		Assert.assertEquals(flage, true);
	}
	

}
