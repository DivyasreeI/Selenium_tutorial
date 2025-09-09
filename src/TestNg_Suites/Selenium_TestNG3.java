package TestNg_Suites;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Selenium_TestNG3 extends ConfTest1
{
	
	@Test
	public void verify_cna_text()
	{
		String actual_cna_text = driver.findElement(By.partialLinkText("ate new")).getText();
		
		Assert.assertEquals(actual_cna_text, "Create new account");
	}

}
