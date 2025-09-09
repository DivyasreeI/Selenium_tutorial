package basics;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Multiple_window_handling {
	
	//getWindowHandle(), getWindowhandles()

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.fb.com");
		
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
		driver.findElement(By.xpath("//a[@data-testid='open-registration-form-button']")).click();
		
		System.out.println("parent window title = "+ driver.getTitle());
		
		String parentWidnow = driver.getWindowHandle();
		
		driver.findElement(By.id("privacy-link")).click();
		
		Set<String> childWindow = driver.getWindowHandles();
		
		for(String child : childWindow)
		{
			if(!parentWidnow.equals(child))
			{
				driver.switchTo().window(child);
				
				System.out.println("Child window title = "+ driver.getTitle());
				
				String childWin_text = driver.findElement(By.xpath("//div[@class='x78zum5 xdt5ytf']/h2/span")).getText();
				
				System.out.println("Child window text = "+ childWin_text);
				
				//driver.close();
				
			}
		}
		
		driver.switchTo().window(parentWidnow);
		
		driver.findElement(By.name("firstname")).sendKeys("Divya");
		
		Thread.sleep(3000);
		
		//driver.close();
		
		driver.quit();
	}

}
