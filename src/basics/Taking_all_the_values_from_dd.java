package basics;

import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Taking_all_the_values_from_dd {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		
		driver.manage().window().maximize();
		
		WebElement ele = driver.findElement(By.id("country"));
		
		Select sel = new Select(ele);
		
		List<WebElement> li = sel.getOptions();
		
		System.out.println(li.size());
		
		System.out.println(li.getFirst().getText());
		
		System.out.println(li.getLast().getText());
		
		System.out.println("==============");
		
		/*System.out.println("====for loop===");
		
		for(int i=0; i<li.size(); i++)
		{
			System.out.println(li.get(i).getText());
		}*/
		
		/*System.out.println("====for each===");
		
		for(WebElement aa : li)
		{
			System.out.println(aa.getText());
		}*/
		
		/*System.out.println("===Iterator====");
		
		Iterator<WebElement> it = li.iterator();
		
		while(it.hasNext())
		{
			System.out.println(it.next().getText());
		}
		*/
		
		System.out.println("=====List Iterator=====");
		
		ListIterator<WebElement> lit = li.listIterator();
		
		while(lit.hasNext())
		{
			System.out.println(lit.next().getText());
		}
		
		System.out.println("Reverse===");
		
		while(lit.hasPrevious())
		{
			System.out.println(lit.previous().getText());
		}
		
		
		
		
		
		
	}

}
