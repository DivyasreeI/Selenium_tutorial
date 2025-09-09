package basics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CSS_Locator {
	
	//  tagname#id,  tagname.classname, tagname[atrribute_name='value'], tagname[attribute*='partial_value'] --> contains

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.fb.com");
		
		driver.manage().window().maximize();
		
		driver.findElement(By.cssSelector("#email")).sendKeys("JavaSelenium");
		driver.findElement(By.cssSelector("input[name='pass']")).sendKeys("2343455");
		String f1 = driver.findElement(By.cssSelector("._8eso")).getText();
		System.out.println(f1);
		
		String f2 = driver.findElement(By.cssSelector("[id*='0_0']")).getText();
		System.out.println(f2);
		
		String f3 = driver.findElement(By.cssSelector("[id^='u_0_0']")).getText();
		System.out.println(f3);
		

	}

}
