package SeleniumE2;

import static org.testng.Assert.assertTrue;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;





public class radiobutton {
	
	WebDriver driver;
	
	
	
	@BeforeMethod
	
	public void setup() {
		
		driver = new ChromeDriver();
		
		driver.get("https://Testautomationpractice.blogspot.com/");
		  
		driver.manage().window().maximize();
	}
	
	
	
  @Test(groups="SmokeTest")
  public void Test1_radiobutton() {
	 
	WebElement Gender =  driver.findElement(By.xpath("//*[@id=\"male\"]"));
	  
	  if(!Gender.isSelected()) {
		  
		  Gender.click();
	  }
  }
  
  @Test
  public void Test2_checkbox() {
	  
	  
	WebElement Sunday =  driver.findElement(By.xpath("//*[@id=\"sunday\"]"));
	WebElement Monday =  driver.findElement(By.xpath("//*[@id=\"monday\"]"));
	
	Sunday.click();
	Monday.click();
	
	System.out.println("Value of Monday -----  "+ Monday.getAttribute("value"));
	System.out.println("Value of property" + Monday.getDomProperty("tagname"));
	
	  
	  if(Sunday.isSelected()) {
		  
		  Sunday.click();
	  }
	  
	  Assert.assertTrue(Sunday.isSelected());
  }
  
  /**
 * 
 */
@Test
  
  public void DropDown() {
	  
	Select sel =new Select(  driver.findElement(By.xpath("//*[@id=\"country\"]"))) ;
	sel.selectByVisibleText("//India");
	
	
	Select sel2 =new Select(  driver.findElement(By.xpath("//*[@id=\"animals\"]"))) ;
	sel2.selectByVisibleText("Dog");
	sel2.selectByIndex(3);
	sel2.selectByValue("elephant");
	
	
	  
	  
  }
}
