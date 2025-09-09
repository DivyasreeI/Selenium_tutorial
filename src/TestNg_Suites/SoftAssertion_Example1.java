package TestNg_Suites;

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

public class SoftAssertion_Example1 {
	
	WebDriver driver;
	
	@BeforeTest
	public void setUp()
	{
		driver = new ChromeDriver();
		driver.get("https://www.facebook.com");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	}
	
	@Test(enabled = false)
	public void verifyFemale_radiobtn()
	{
		driver.findElement(By.linkText("Create new account")).click();
		
		WebElement fradio =driver.findElement(By.xpath("//input[@class='_8esa' and @value='1']"));
		
		System.out.println("Assertion 1  start");
		
		boolean f1 = fradio.isEnabled();
		
		Assert.assertEquals(f1, true);
		
		System.out.println("Assertion 1 completed");
		
		
		System.out.println("Assertion 2 start");
		
		boolean f2 = fradio.isSelected();
		
		Assert.assertEquals(f2, true);
		
		System.out.println("Assertion 2 completed");
		
		System.out.println("Assertion 3 start");
		
		boolean f3 = fradio.isDisplayed();
		
		Assert.assertEquals(f3, true);
		
		System.out.println("Assertion 3 completed");
		
	}
	
	@Test
	public void verifyFemale_radiobtn1()
	{
		
		SoftAssert soft = new SoftAssert();
		
		
		driver.findElement(By.linkText("Create new account")).click();
		
		WebElement fradio =driver.findElement(By.xpath("//input[@class='_8esa' and @value='1']"));
		
		System.out.println("Assertion 1  start");
		
		boolean f1 = fradio.isEnabled();
		
		soft.assertEquals(f1, true);
		
		System.out.println("Assertion 1 completed");
		
		
		System.out.println("Assertion 2 start");
		
		boolean f2 = fradio.isSelected();
		
		soft.assertEquals(f2, true);
		
		System.out.println("Assertion 2 completed");
		
		System.out.println("Assertion 3 start");
		
		boolean f3 = fradio.isDisplayed();
		
		soft.assertEquals(f3, true);
		
		System.out.println("Assertion 3 completed");
		
		soft.assertAll();
		
	}
	
	
	@AfterTest
	public void tearDown()
	{
		driver.close();
	}

}
