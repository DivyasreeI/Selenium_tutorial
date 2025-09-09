package basics;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Scrolldown_and_up_window {

	public static void main(String[] args) throws InterruptedException {
		
		ChromeOptions opt = new ChromeOptions();
		
		opt.addArguments("--disable-notifications");
		
		WebDriver driver = new ChromeDriver(opt);
		
		driver.get("https://www.rediff.com");
		
		driver.manage().window().maximize();
		
		
		/*int a = 10;
		
		float b = (float)a;*/
		
		Thread.sleep(3000);
		
		JavascriptExecutor js = (JavascriptExecutor)driver; //type casting
		
		
		js.executeScript("window.scroll(0,2500)");
		
		
		Thread.sleep(3000);
		
		js.executeScript("window.scrollBy(0,-2500)");

	}

}
