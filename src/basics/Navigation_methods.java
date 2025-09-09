package basics;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class Navigation_methods {

	public static void main(String[] args) throws InterruptedException  {
		
		WebDriver driver = new EdgeDriver();
		
		driver.get("https://www.fb.com");
		
		driver.manage().window().maximize();
		
		Thread.sleep(3000);
		
		//Navigation methods --> navigate().to(), navigate().back(), navigate().forward(), navigate().refresh()
		
		driver.navigate().to("https://instagram.com");
		
		Thread.sleep(3000);
		
		driver.navigate().back();
		
		Thread.sleep(3000);
		
		driver.navigate().forward();
		
		Thread.sleep(5000);
		
		driver.navigate().refresh();
		
		Thread.sleep(3000);
		
		driver.close();

	}

}
