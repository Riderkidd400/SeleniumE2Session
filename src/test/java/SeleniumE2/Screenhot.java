package SeleniumE2;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Screenhot {
  @Test
  public void Screenshot() throws IOException {
	  
	  
	  WebDriver driver = new ChromeDriver();
	  
	  driver.get("https://Automationbookstore.dev");
	  
	  driver.manage().window().maximize();
	  
	  
	  TakesScreenshot ss = (TakesScreenshot)driver;
	  
	  File srcfile = ss.getScreenshotAs(OutputType.FILE);
	  
	 String filepath = System.getProperty("user.dir") + "/screenshots/" + System.currentTimeMillis() + ".png";
	  
	  FileUtils.copyFile(srcfile, new File(filepath));
	  
	  
  }
}
