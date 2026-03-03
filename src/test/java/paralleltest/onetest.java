package paralleltest;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class onetest {
	
	static WebDriver driver;
	
	
  @Test
  public void Test1() {
	  
	  driver = new ChromeDriver();
	  driver.manage().window().maximize();
	  long id = Thread.currentThread().getId();
	  System.out.println("Test 1 ID is : " + id);
	  
  }
  
  @Test
  public void Test2() {
	  
	  driver = new ChromeDriver();
	  driver.manage().window().maximize();
	  long id = Thread.currentThread().getId();
	  System.out.println("Test 2 ID is : " + id);
	  
  }
  
  @Test
  public void Test3() {
	  
	  driver = new ChromeDriver();
	  driver.manage().window().maximize();
	  long id = Thread.currentThread().getId();
	  System.out.println("Test 3 ID is : " + id);
	  
  }
}
