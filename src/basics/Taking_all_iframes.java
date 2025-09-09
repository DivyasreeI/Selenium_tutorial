package basics;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Taking_all_iframes {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.rediff.com");
		
		driver.manage().window().maximize();
		
		List<WebElement> ele = driver.findElements(By.tagName("iframe"));
		
		System.out.println("Total frames in rediff.com = " + ele.size());
		
		for(WebElement  fn : ele)
		{
			System.out.println("Frame ID "+ fn.getAttribute("id")+"\n" +"Frame Name ="+ fn.getAttribute("name"));
		}
	}

}
