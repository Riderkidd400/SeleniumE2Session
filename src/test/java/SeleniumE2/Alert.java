package SeleniumE2;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Alert {
  @Test
  public void AlertsTesting() {
	  
	  
 WebDriver driver = new ChromeDriver();
	  
	  driver.manage().window().maximize();
	  
	  driver.get("https://Testautomationpractice.blogspot.com/");
	  
	  driver.findElement(By.xpath("//*[@id=\"alertBtn\"]")).click();
	  
	  org.openqa.selenium.Alert alert = driver.switchTo().alert();
	  
	  alert.accept();
	  
	  driver.findElement(By.xpath("//*[@id=\"confirmBtn\"]")).click();
	  
	  org.openqa.selenium.Alert confirm = driver.switchTo().alert();
	  
	  confirm.dismiss();
	  
	  
	  driver.findElement(By.xpath("//*[@id=\"promptBtn\"]")).click();
	  
	  org.openqa.selenium.Alert prompt = driver.switchTo().alert();
	  
	  prompt.sendKeys("MK");
	  
	  prompt.accept();
	  
	 Set<String> Expected = (Set<String>) driver.findElement(By.xpath("//*[@id=\"demo\"]"));
	 

	 
	 String Actual = "Hello MK! How are you today?";
	 
	 Assert.assertEquals(Expected, Actual);
	  
	  System.out.println(Expected);
  }
}
