package SeleniumE2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class MouseActions {
	

	WebDriver driver;
	Actions action;
	
	@BeforeTest
	
	public void setup() {
		
		driver = new ChromeDriver();
		
		driver.get("https://Testautomationpractice.blogspot.com/");
		  
		driver.manage().window().maximize();
		
		 action = new Actions(driver);
	}
	
  @Test
  public void MouseActions() {
	  
	  //scrollto
	  
	  WebElement copytext = driver.findElement(By.xpath("//*[@ondblclick=\"myFunction1()\"]"));
	  
	  action.scrollToElement(copytext).perform();
	  
	  
	  //Hover
	  
	  WebElement hover = driver.findElement(By.xpath("//*[@class=\"dropbtn\"]"));
	  
	  action.moveToElement(hover).perform();
	  
	  //click
	  
	  WebElement click = driver.findElement(By.linkText("Laptops"));
	  
	  action.click(click).perform();
	  
	  
	  //Doubleclick
	  
	 // WebElement doubleclick = driver.findElement(By.linkText("Laptops"));
	  
	  action.doubleClick(click).perform();
  }
}
