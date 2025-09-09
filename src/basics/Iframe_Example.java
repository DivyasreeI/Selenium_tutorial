package basics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Iframe_Example {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.rediff.com");
		
		driver.manage().window().maximize();
		
		String t1 =	driver.findElement(By.xpath("//div[@class='toplinks']/a[1]")).getText();
		
		System.out.println(t1);
		
		//driver.switchTo().frame("moneyiframe"); // using id or name
		
		// driver.switchTo().frame(0); //using index
		
		WebElement x1 = driver.findElement(By.xpath("//iframe[@title='Rediff Money Widget']"));
		
		driver.switchTo().frame(x1);
		
		
		String t2 = driver.findElement(By.xpath("//span[text()='BSE']")).getText();
		
		System.out.println(t2);
		
		String t3 = driver.findElement(By.xpath("//span[text()='NSE']")).getText();
		
		System.out.println(t3);
		
		driver.switchTo().defaultContent();
		
		
		String t4= driver.findElement(By.linkText("Money")).getText();
		
		System.out.println(t4);

	}

}
