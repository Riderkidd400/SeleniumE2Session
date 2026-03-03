package paralleltest;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

public class twotest {
	
	static WebDriver driver;
	
	
  @Test
  public void Test1() {
	  
	  driver = new EdgeDriver();
	  driver.manage().window().maximize();
	  long id = Thread.currentThread().getId();
	  System.out.println("Test 1 ID is : " + id);
	  
  }
  
  @Test
  public void Test2() {
	  
	  driver = new EdgeDriver();
	  driver.manage().window().maximize();
	  long id = Thread.currentThread().getId();
	  System.out.println("Test 2 ID is : " + id);
	  
  }
  
  @Test
  public void Test3() {
	  
	  driver = new EdgeDriver();
	  driver.manage().window().maximize();
	  long id = Thread.currentThread().getId();
	  System.out.println("Test 3 ID is : " + id);
	  
  }
}
