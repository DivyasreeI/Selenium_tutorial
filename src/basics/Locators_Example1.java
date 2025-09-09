package basics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Locators_Example1 {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		
		driver.navigate().to("https://www.fb.com");
		
		driver.manage().window().maximize();
		
		Thread.sleep(3000);
		
		//id
		driver.findElement(By.id("email")).sendKeys("divya@gmail.com");
		
		Thread.sleep(3000);
		
		//name
		driver.findElement(By.name("pass")).sendKeys("divya@123");
		
		//classname
		
		String homePage_text = driver.findElement(By.className("_8eso")).getText();
		
		System.out.println(homePage_text);
		
		//linkText
		
		String fp1 = driver.findElement(By.linkText("Forgot password?")).getText();
		
		System.out.println("Using Link text locator = "+ fp1);
		
		//partialLink Text
		String fp2 = driver.findElement(By.partialLinkText("rd?")).getText();
		
		System.out.println("using partital link text locator = "+ fp2);

	}

}
