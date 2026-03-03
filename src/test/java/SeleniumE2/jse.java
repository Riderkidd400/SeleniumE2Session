package SeleniumE2;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class jse {
  @Test
  public void javscript() {
	  

		WebDriver driver = new ChromeDriver();
		
		driver.get("https://Testautomationpractice.blogspot.com/");
		  
		driver.manage().window().maximize();
		
		JavascriptExecutor jse = (JavascriptExecutor)driver;
		jse.executeScript("window.scrollTo(10,document.body.scrollHeight)");
	  
	  
	  
  }
  
  
  
  
  
}
