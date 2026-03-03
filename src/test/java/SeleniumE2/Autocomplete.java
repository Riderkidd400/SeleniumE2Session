package SeleniumE2;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Autocomplete {
	
	public final String myelement = "AppleScript" ;
	
	
  @Test
  public void autoc() throws InterruptedException {
	  
	  
	  
	  WebDriver driver = new ChromeDriver();
	  
	 driver.manage().window().maximize();
	 
	 driver.get("https://jqueryui.com/autocomplete/");
	 
	 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	  
	 WebElement frame = driver.findElement(By.xpath("//*[@class=\"demo-frame\"]"));
	 
	 driver.switchTo().frame(frame);
	 
	 driver.findElement(By.id("tags")).sendKeys("a");
	 
	// Thread.sleep(2000);
	 
	 List<WebElement> list = driver.findElements(By.xpath("//*[@id=\"ui-id-1\"]"));
	 
	 for(WebElement listofelement :list) {
		 
		 System.out.println(listofelement.getText());
		 
		// Thread.sleep(1000); }
		 
		 if(!listofelement.getText().equalsIgnoreCase(myelement)) {
			 
			 listofelement.click();
			 
			 System.out.println(myelement + " is selected ");
			
		 }
	 }
	 
	 
  }
}
