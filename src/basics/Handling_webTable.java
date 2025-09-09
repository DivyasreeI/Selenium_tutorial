package basics;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Handling_webTable {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://money.rediff.com/gainers/bse/daily/groupa?src=gain_lose");
		
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
		
		//single column in a row
		
		String single_column = driver.findElement(By.xpath("//table[@class='dataTable']/tbody/tr[7]/td[1]")).getText();
		
		System.out.println(single_column);
		
		//single row
		
		String single_row = driver.findElement(By.xpath("//table[@class='dataTable']/tbody/tr[7]")).getText();
		
		System.out.println(single_row);
		
		//entire table
		
		System.out.println("==========================");
		
		List<WebElement> table_tr = driver.findElements(By.xpath("//table[@class='dataTable']/tbody/tr"));
		
		System.out.println(table_tr.size());
		
		for(WebElement  ele  : table_tr)
		{
			System.out.println(ele.getText());
		}
	}

}
