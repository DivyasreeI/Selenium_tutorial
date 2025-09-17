package Tasks;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Demo_Register1 {
	
	 WebDriver driver;
	
	@BeforeTest
	public void setUp()
	{
		driver =new ChromeDriver();
		driver.get("https://demo.guru99.com/test/newtours/register.php");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
	}
	
	@Test
	public void Tc_001() throws InterruptedException
	{
		
		    driver.findElement(By.name("firstName")).sendKeys("Divya");
		    driver.findElement(By.xpath("//input[@name='lastName']")).sendKeys("sree");
		    driver.findElement(By.xpath("//input[contains(@name,'phone')]")).sendKeys("4142665678");
		    driver.findElement(By.xpath("//input[contains(@name,'address1')]")).sendKeys("77greystone");
		    driver.findElement(By.xpath("//input[contains(@name,'cit')]")).sendKeys("NewYork");
		    driver.findElement(By.xpath("//input[starts-with(@name,'st')]")).sendKeys("NY");
		    driver.findElement(By.xpath("//input[starts-with(@name,'po')]")).sendKeys("61418");
		    Thread.sleep(3000);
		    WebElement countryCode=driver.findElement(By.name("country"));
		    Select s1= new Select(countryCode);
		    s1.selectByValue("UNITED STATES");
		    
		    Thread.sleep(3000);
		    driver.findElement(By.cssSelector(".cb-close")).click();
		    Thread.sleep(3000);
		    
		    driver.findElement(By.id("email")).sendKeys("div@gmail.com");
		    driver.findElement(By.xpath("//input[starts-with(@name,'pas')]")).sendKeys("1234");
		    driver.findElement(By.name("confirmPassword")).sendKeys("1234");
		    
		    Thread.sleep(3000);
		    
		    driver.findElement(By.xpath("//input[@name='submit']")).click();
		    
		    Thread.sleep(3000);
		    
		    String f1 = driver.findElement(By.xpath("html/body/div[2]/table/tbody/tr[1]/td[2]/table/tbody/tr[4]/td/table/tbody/tr/td[2]/table/tbody/tr[3]/td/p[1]/font/b")).getText();
		    
		    System.out.println(f1);
		    
		    String f2 = driver.findElement(By.xpath("html/body/div[2]/table/tbody/tr[1]/td[2]/table/tbody/tr[4]/td/table/tbody/tr/td[2]/table/tbody/tr[3]/td/p[2]/font")).getText();
		    System.out.println(f2);
		    String ar[]= new String[2];
		    ar[0]=f1;
		    ar[1]=f2;
		   System.out.println( driver.getCurrentUrl());
		
	}
	
	@AfterTest
	public void tearDown()
	{
		driver.close();
	}

}
