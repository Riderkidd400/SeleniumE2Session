package dataDriven;

import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.opencsv.CSVReader;
import com.opencsv.exceptions.CsvValidationException;




public class csvreader {
	
	WebDriver driver;
	
	@BeforeTest
	public void setup() {
	
		driver = new ChromeDriver();
		  
		driver.manage().window().maximize();
		
	}
	
	@AfterTest
	public void quit() {
	
		driver.close();
		
	}
	
	
	
  @Test(dataProvider = "logindata")
  public void login(String Username, String Password) {
	
	  driver.get("https://www.saucedemo.com/");
	
	  driver.findElement(By.id("user-name")).sendKeys(Username);
	  
	  driver.findElement(By.id("password")).sendKeys(Password);
	  
	  driver.findElement(By.id("login-button")).click();
	  
	//  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	  
//	  WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
//	  
//	  wait.until(ExpectedConditions.alertIsPresent());
//	  
//	  Alert alert = driver.switchTo().alert();
//	  
//	  alert.accept();
	  
	  
  }
  
  @DataProvider(name = "logindata")
  public Object[][] getdata() throws CsvValidationException, IOException{
	  
	  String path = System.getProperty("user.dir") + "//src//test//resources//testData//loginData.csv" ;
	  
	  CSVReader reader = new CSVReader(new FileReader(path));
	  
	  String cols[];
	  
	  ArrayList<Object> list = new ArrayList<Object>();
	  
	  while((cols = reader.readNext()) != null) {
		  
		  Object record[] = {cols[0],cols[1]};
		  
		  list.add(record);
	  }
	  
		reader.close();
		
		return list.toArray(new Object[list.size()][]);
	  
	
	  
	  
	  
  }
}
