package Tasks;

import static org.testng.Assert.assertEquals;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.Test;

import SeleniumE2.Alert;

public class Tsak1_DemoBlaze {
  @Test
  public void ekart() throws Exception {
	  
	  WebDriver driver = new ChromeDriver();
	  
	  Actions action = new Actions(driver);
	  
	  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	  
	  driver.manage().window().maximize();
	  
	  driver.get("https://Demoblaze.com");
	  
	  ///login
	  
	  driver.findElement(By.xpath("//*[@id=\"login2\"]")).click();
	  
	  
	  
	  String username = "//*[@id=\"loginusername\"]";
	  String password = "//*[@id=\"loginpassword\"]";
	  String login = "//*[@onclick=\"logIn()\"]";
	  
	  Thread.sleep(1000);
	  
	  driver.findElement(By.xpath(username)).sendKeys("SANKAR");
	  driver.findElement(By.xpath(password)).sendKeys("mani");
	  driver.findElement(By.xpath(login)).click();
	  
	  Thread.sleep(1000);
	  
	  WebElement product = driver.findElement(By.xpath("//a[contains(text(),'Samsung galaxy s6')]"));
	  
	 String productname =  product.getText();
	  
	  System.out.println(product);
	  
	  action.scrollToElement(product).perform();
	  
	  Thread.sleep(1000);
	  
	  product.click();
	  
	  driver.findElement(By.xpath("//*[contains(text(),'Add to cart')]")).click();
	  
	  Thread.sleep(1000);
	  
	  org.openqa.selenium.Alert alert = driver.switchTo().alert();
	  
	  alert.accept();
	  
	  driver.findElement(By.id("cartur")).click();
	  
	  Thread.sleep(1000);
	  
	  String P_name = driver.findElement(By.xpath("//*[contains(text(),'Samsung galaxy s6')]")).getText();
	  
	  System.out.println(P_name);
	  
	  
	  
	//  boolean validation = productname.equalsIgnoreCase("Samsung galaxy s6");
	//  assertEquals(productname, "Samsung galaxy s6");
	  
	  
	  
  }
}
