package basics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Xpath_Example {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.facebook.com");
		
		driver.manage().window().maximize();
		
		//Single attribute
		
		driver.findElement(By.xpath("//input[@data-testid='royal-email']")).sendKeys("ram");
		
		Thread.sleep(3000);
		
		driver.findElement(By.xpath("//input[@aria-label='Email or phone number']")).clear();
		
		//text()
		String fp1 = driver.findElement(By.xpath("//a[text()='Forgot password?']")).getText();
		
		System.out.println("using text function =" + fp1);
		
		String lg = driver.findElement(By.xpath("//button[text()='Log In']")).getText();
		
		System.out.println("using text function ="+ lg);
		
		//contains text()
		
		String fp2 = driver.findElement(By.xpath("//a[contains(text(),'pass')]")).getText();
		
		System.out.println("using contains text = "+ fp2);
		
		String lg2 = driver.findElement(By.xpath("//button[contains(text(),' In')]")).getText();
		
		System.out.println("using contains text = "+ lg2);
		
		//starts-with text()
		
		String fp3 = driver.findElement(By.xpath("//a[starts-with(text(),'Fo')]")).getText();
		
		System.out.println("using starts-with text = "+ fp3);
		
		String lg3 = driver.findElement(By.xpath("//button[starts-with(text(),'L')]")).getText();
		
		System.out.println("using starts-with text = "+ lg3);
		
		
		//contains attribute
		
		String cna1 = driver.findElement(By.xpath("//a[contains(@id,'_0_0_')]")).getText();
		
		System.out.println("using contains attribute id = "+ cna1);
		
		
		//starts-with attribute
		
		String cna2 = driver.findElement(By.xpath("//a[starts-with(@id,'u_0_0')]")).getText();
		
		System.out.println("using starts-with attribute id = "+ cna2);
		
		
		
		

	}

}
