package SeleniumE2;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class wait {
  @Test
  public void waits() {
	  
	  String data = "Data loaded with AJAX get request";
	  
	  WebDriver driver = new ChromeDriver();
	  
	  driver.manage().window().maximize();
	  
	  driver.get("http://uitestingplayground.com/ajax");
	  
	 // driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	  
	  WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
	  
	 WebElement Button = driver.findElement(By.id("ajaxButton"));
	 
	  Button.click();
	  
	 WebElement response = driver.findElement(By.id("content"));
	  
	  wait.until(ExpectedConditions.textToBePresentInElement(response, data ));
	  
	 String newdata = response.getText();
	 
	 System.out.println(newdata);
	  
  if(!data.equalsIgnoreCase(newdata)) {
		  
		  System.out.println("MAtched" );
	  }else {
		  
		  System.out.println("Not Matched");
	  }
  
  }
}
