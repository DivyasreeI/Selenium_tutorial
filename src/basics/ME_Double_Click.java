package basics;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ME_Double_Click {

	public static void main(String[] args) throws InterruptedException {
		
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://demo.guru99.com/test/simple_context_menu.html");
		
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
		WebElement ele1 = driver.findElement(By.xpath("//button[contains(text(),'To See Alert')]"));
		
		Actions act = new Actions(driver);
		
		Thread.sleep(3000);
		
		act.doubleClick(ele1).build().perform();
		
		Alert alt  = driver.switchTo().alert();
		
		System.out.println("Alert Text = " + alt.getText());
		
		Thread.sleep(3000);
		
		alt.accept();
		
		
		
		

	}

}
