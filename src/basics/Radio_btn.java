package basics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Radio_btn {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		
		driver.manage().window().maximize();
		
		WebElement female_radio = driver.findElement(By.xpath("//input[@type='radio'][@value='f']"));
		
		boolean f1 = female_radio.isDisplayed();
		
		System.out.println("Female radio button is display = "+ f1);
		
		boolean f2 = female_radio.isEnabled();
		
		System.out.println("Female radio buttion is enable = "+ f2);
		
		boolean f3 = female_radio.isSelected();
		
		System.out.println("Female readio button is select = "+ f3);
		
		female_radio.click();
		
		boolean f4 = female_radio.isSelected();
		
		System.out.println("After clicking female readio button is select = "+ f4);
		
		
		
		
		

	}

}
