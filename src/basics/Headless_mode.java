package basics;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

public class Headless_mode {

	public static void main(String[] args) {
		
		/*ChromeOptions opt = new ChromeOptions();
		
		opt.addArguments("--headless");
		
		WebDriver driver = new ChromeDriver(opt);
		
		driver.get("https://www.facebook.com");
		
		driver.manage().window().maximize();
		
		System.out.println(driver.getTitle());
		
		System.out.println(driver.getCurrentUrl());
		
		driver.close();*/
		
		FirefoxOptions opt = new FirefoxOptions();
		
		opt.addArguments("--headless");
		
		WebDriver driver = new FirefoxDriver(opt);
		
		driver.get("https://www.facebook.com");
		
		driver.manage().window().maximize();
		
		System.out.println(driver.getTitle());
		
		System.out.println(driver.getCurrentUrl());
		
		driver.close();

	}

}
