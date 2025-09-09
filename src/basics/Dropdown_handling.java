package basics;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Dropdown_handling {

	public static void main(String[] args) throws InterruptedException {
		
		//Select class --> selectbyvisibletext, select by value, select by index
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
		WebElement country_dd = driver.findElement(By.id("country"));
		
		Thread.sleep(3000);
		
		Select sel = new Select(country_dd);
		
		sel.selectByVisibleText("United States");
		
		Thread.sleep(3000);
		
		sel.selectByValue("75");
		
		Thread.sleep(3000);
		
		sel.selectByIndex(10);	
	}

}
