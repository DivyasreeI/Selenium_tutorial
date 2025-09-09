package basics;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

public class Handling_notification {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
//		ChromeOptions opt = new ChromeOptions();
//		
//		opt.addArguments("--disable-notifications");
//		
//		WebDriver driver = new ChromeDriver(opt);
//		
//		driver.get("https://www.rediff.com");
//		
//		driver.manage().window().maximize();

		
		FirefoxOptions opt = new FirefoxOptions();
		
		opt.addArguments("--disable-notifications");
		
		WebDriver driver = new FirefoxDriver(opt);
		
		driver.get("https://www.rediff.com");
		
		driver.manage().window().maximize();

		
	}

}
