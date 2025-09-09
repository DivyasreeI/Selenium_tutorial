package basics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Basic_Method2 {

	public static void main(String[] args) {
		
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.rediff.com");
		
		driver.manage().window().maximize();
		
		String attr_value = driver.findElement(By.className("signin")).getDomAttribute("title");
		
		System.out.println(attr_value);
		
		String attr_value1 = driver.findElement(By.xpath("//a[@title='Already a user? Sign in']")).getDomAttribute("href");
		
		System.out.println(attr_value1);
	}

}
