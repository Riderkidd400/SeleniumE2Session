package SeleniumE2;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class windowhandle {
  @Test
  public void window() {
	  
WebDriver driver = new ChromeDriver();
	  
	  driver.manage().window().maximize();
	  
	  driver.get("https://Testautomationpractice.blogspot.com/");
	  
	  String MainWindow = driver.getWindowHandle();
	  
	  System.out.println(MainWindow);
	  
	  driver.findElement(By.xpath("//*[@onclick=\"myFunction()\"]")).click();
	  
	  Set<String> win = driver.getWindowHandles();
	  
	  System.out.println(driver.getTitle());
	  
	  for(String newwin : win) {
		  
		  System.out.println(newwin);
		  
		  if(!newwin.equalsIgnoreCase(MainWindow)) {
			  
			  driver.switchTo().window(newwin);
			  System.out.println(driver.getTitle());
		  }
 
		  
	  }
	  
	  driver.switchTo().window(MainWindow);
	  
	  driver.findElement(By.xpath("//*[@id=\"PopUp\"]")).click();
	  
  }
}
