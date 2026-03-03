package SeleniumE2;

import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.Test;

public class FirstScript {
  @Test
  public void loinTest() {
	  
	  
	  Map<String, Object> prefs = new HashMap();
	  
	  prefs.put("credentials_enable_service",false);
	  prefs.put("profile.password_manager_enabled", false);
	  prefs.put("profile.password_manager_leak_detection", false);
			  
			  
	  ChromeOptions options = new ChromeOptions();
	  
	  options.setExperimentalOption("prefs", prefs);
	  
	  WebDriver driver = new ChromeDriver(options);
	  
	  driver.get("https://the-internet.herokuapp.com/login");
	  
	  driver.manage().window().maximize();
	  
	//  driver.findElement(By.xpath(null));
	  
	//  driver.findElement(By.id("username")).sendKeys("tomsmith");
	  
	  driver.findElement(By.xpath("//*[@id=\"username\"]")).sendKeys("tomsmith");
	  
	//  driver.findElement(By.name("password")).sendKeys("SuperSecretPassword!");
	  
	  driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys("SuperSecretPassword!");
	  
	//  driver.findElement(By.className("radius")).click();
	  
	  driver.findElement(By.tagName("button")).click();
	  
	//  driver.findElement(By.linkText("Elemental Selenium")).click();
	  
	  driver.findElement(By.partialLinkText("Selenium")).click();
	  
	  
  }
}
