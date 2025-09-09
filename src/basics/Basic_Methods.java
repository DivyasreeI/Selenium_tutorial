package basics;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Basic_Methods {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.fb.com");
		
		driver.manage().window().maximize();
		
		String actual_title = driver.getTitle();
		
		System.out.println(actual_title);
		
		String actualUrl = driver.getCurrentUrl();
		
		System.out.println(actualUrl);
		
		

	}

}
