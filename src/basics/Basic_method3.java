package basics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Basic_method3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.fb.com");
		
		driver.manage().window().maximize();
		
		System.out.println(driver.getTitle());
		
		System.out.println(driver.getCurrentUrl());
		
		System.out.println(driver.getPageSource());
		
		WebElement un = driver.findElement(By.cssSelector("#email"));
		
		String f_size = un.getCssValue("font-size");
		
		System.out.println(f_size);
		
		String un_width = un.getCssValue("width");
		
		System.out.println(un_width);
		
		String un_height = un.getCssValue("height");
		
		System.out.println(un_height);
		
		un.sendKeys("Divyashree");
		
		System.out.println(un.getAttribute("value"));
		
		System.out.println(un.getAccessibleName());
		
		System.out.println(un.getAriaRole());
		
		System.out.println(un.getTagName());
		
		System.out.println(un.getDomAttribute("id"));
		
		System.out.println(un.getAttribute("id"));
		
		System.out.println(un.getDomProperty("id"));
		
		

	}

}
