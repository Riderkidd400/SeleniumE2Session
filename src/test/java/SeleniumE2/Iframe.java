package SeleniumE2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class Iframe {
  @Test
  public void frame() {
	  
	  WebDriver driver = new ChromeDriver();
	  
	  Actions action = new Actions(driver);
	  
	  driver.manage().window().maximize();
	  
	  driver.get("https://jqueryui.com/tooltip/");
	  
	  
	 action.scrollByAmount(10, 200).perform();
	  
	  driver.switchTo().frame(driver.findElement(By.xpath("//*[@class=\"demo-frame\"]")));
	  
	//  WebElement seeage = driver.findElement(By.xpath("//*[@for=\"age\"]"));
	  
	  WebElement age = driver.findElement(By.xpath("//*[@id=\"age\"]"));
	  
	  action.moveToElement(age).perform();
	  
	  
	  
  }
}
