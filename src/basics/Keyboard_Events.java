package basics;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Keyboard_Events {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://demo.guru99.com/test/newtours/register.php");
		
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
		driver.findElement(By.name("firstName")).sendKeys("Divya");
		
		Thread.sleep(3000);
		
		Actions act = new Actions(driver);
		
		act.sendKeys(Keys.TAB).sendKeys("saree").sendKeys(Keys.TAB).sendKeys("079494949554")
		.sendKeys(Keys.TAB).sendKeys("Divya@gmail.com").build().perform();
		

	}

}
