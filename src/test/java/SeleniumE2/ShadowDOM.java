package SeleniumE2;

import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class ShadowDOM {
  /**
 * 
 */
@Test
  public void shadow() {
	  
 WebDriver driver = new ChromeDriver();
	  
	  driver.manage().window().maximize();
	  
	  driver.get("https://Testautomationpractice.blogspot.com/");
	  
	  WebElement host = driver.findElement(By.xpath("//*[@id=\"shadow_host\"]"));
	  
	  SearchContext context = host.getShadowRoot();
	  
	  context.findElement(By.cssSelector("input[type='text']")).sendKeys("ADV");
	  
	  
  }
}
