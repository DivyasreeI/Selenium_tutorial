package basics;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Synchronization_Ex1 {
	
	//implicitly wait, explicitly wait, fluent wait
	
	//explicitly wait : driver can wait for a particular time to load specific web element into the web page

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		driver.manage().window().maximize();
		
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		
		WebElement un = driver.findElement(By.cssSelector("input[name='username']"));
		
		By un_ele = By.cssSelector("input[name='username']");
		
		wait.until(ExpectedConditions.presenceOfElementLocated(un_ele));
		
		un.sendKeys("Admin");
		
		driver.findElement(By.name("password")).sendKeys("admin123");
	
		
		driver.findElement(By.xpath("//button[normalize-space(text()='Login')]")).click();

	}

}
