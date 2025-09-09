package basics;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Taking_all_the_links {

	public static void main(String[] args) {
	
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.rediff.com");
		
		driver.manage().window().maximize();
		
		List<WebElement> link = driver.findElements(By.tagName("a"));
		
		System.out.println(link.size());
		
		/*for(WebElement  aa  : link)
		{
			System.out.println(aa.getText());
		}*/
		
		
		/*for(WebElement ele  : link)
		{
			System.out.println(ele.getDomAttribute("href"));
		}*/
		
		
		for(WebElement ee : link)
		{
			System.out.println(ee.getDomAttribute("href")+"===>"+ ee.getText());
		}

	}

}
