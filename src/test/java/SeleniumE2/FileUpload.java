package SeleniumE2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class FileUpload {
  @Test(groups = "RegressionTest")
  public void fileupload() {
	  
	  WebDriver driver = new ChromeDriver();
	  
	  driver.manage().window().maximize();
	  
	  driver.get("https://the-internet.herokuapp.com/upload");
	  
	  WebElement upload = driver.findElement(By.xpath("//*[@id=\"file-upload\"]"));
	  
	  String path = System.getProperty("user.dir") + "/screenshots/" +  "1770789347505.png";
	  
	  upload.sendKeys(path);
	  
	  driver.findElement(By.xpath("//*[@id=\"file-submit\"]")).click();
  }
  
  @Test
  public void filedownload() {
	  
	  WebDriver driver = new ChromeDriver();
	  
	  driver.manage().window().maximize();
	  
	  driver.get("https://the-internet.herokuapp.com/download");
	  
	  driver.findElement(By.linkText("SomeFile.txt")).click();
	  
	 // driver.findElement(By.xpath("//*[@class=\"example\"]")).click();
	 
  }
}
