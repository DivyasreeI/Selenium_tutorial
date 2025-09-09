package basics;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ME_Mouser_Hover {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.naukri.com");
		
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
		WebElement job_ele = driver.findElement(By.xpath("//a[@title='Search Jobs']"));
		
		Thread.sleep(3000);
		
		Actions act  = new Actions(driver);
		
		act.moveToElement(job_ele).build().perform();
		
		Thread.sleep(3000);
		
		driver.findElement(By.xpath("//a[@title='IT jobs']")).click();

	}

}
