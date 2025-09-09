package basics;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Alert_popup2 {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://the-internet.herokuapp.com/javascript_alerts");
		
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//button[contains(text(),'Alert')]")).click();
		
		Alert alt;
		
		alt = driver.switchTo().alert();
		
		Thread.sleep(3000);
		
		String first_alert_text = alt.getText();
		
		System.out.println("First alert box text = "+ first_alert_text);
		
		alt.accept();
		
		Thread.sleep(3000);
		
		driver.findElement(By.xpath("//button[contains(text(),'Conf')]")).click();
		
		System.out.println("===Second Alert====");
		
		alt = driver.switchTo().alert();
		
		String second_alert_text = alt.getText();
		
		System.out.println("Second alert text = "+ second_alert_text);
		
		Thread.sleep(3000);
		
		alt.dismiss();
		
		Thread.sleep(3000);
		
		driver.findElement(By.xpath("//button[contains(text(),'Pro')]")).click();
		
		alt = driver.switchTo().alert();
		
		System.out.println("Third alert text = "+alt.getText());
		
		alt.sendKeys("Divya");
		
		Thread.sleep(5000);
		
		alt.accept();
		
		Thread.sleep(3000);
		
		driver.close();
		

	}

}
