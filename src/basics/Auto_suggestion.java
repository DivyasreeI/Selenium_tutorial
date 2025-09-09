package basics;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Auto_suggestion {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.google.com/");
		
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
		driver.findElement(By.name("q")).sendKeys("selenium");
		
		List<WebElement> opt = driver.findElements(By.xpath("//div[@class='OBMEnb']/ul/li"));
		
		/*for(WebElement ele  : opt)
		{
			
			System.out.println(ele.getText());
		}*/
		
		
		for(WebElement ele: opt)
		{
			if(ele.getText().equals("selenium health benefits"))
			{
				ele.click();
				Thread.sleep(3000);
				break;
			}
		}

	}

}
