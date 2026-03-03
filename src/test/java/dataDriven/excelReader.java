package dataDriven;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class excelReader {
WebDriver driver;
	
	@BeforeTest
	public void setup() {
	
		driver = new ChromeDriver();
		  
		driver.manage().window().maximize();
		
	}
	
	@AfterTest
	public void quit() {
	
		//driver.close();
		
	}
	
	
	
  @Test
  public void login() {
	
	  driver.get("https://www.saucedemo.com/");
	
	  driver.findElement(By.id(ExcelReader("username"))).sendKeys("usernasme");
	  
	  driver.findElement(By.id(ExcelReader("password"))).sendKeys("pass");
	  
	  driver.findElement(By.id(ExcelReader("login"))).click();
	  
	//  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	  
//	  WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
//	  
//	  wait.until(ExpectedConditions.alertIsPresent());
//	  
//	  Alert alert = driver.switchTo().alert();
//	  
//	  alert.accept();
	  
	  
  }
  
  public String ExcelReader(String objname) {
	  
	  String objpath = "";
	  
	  String path = System.getProperty("user.dir") + "//src//test//resources//testData//loginRepo.xlsx" ;
	  
	  XSSFWorkbook workbook = null ;
	  
	  FileInputStream fis;
	  
	try {
		fis = new FileInputStream(path);
		
		workbook = new XSSFWorkbook(fis);
		
	} catch (FileNotFoundException e) {
		
		// TODO Auto-generated catch block
		
		e.printStackTrace();
	}
	
	catch (IOException e) {
		
		// TODO Auto-generated catch block
		
		e.printStackTrace();
		
	}
	  
	  XSSFSheet sheet = workbook.getSheet("Seleniumloginpage");
	  
	  int numofrows = sheet.getLastRowNum();
	  
	 
	  
	  for(int i = 1; i <= numofrows; i++) {
		  
		  XSSFRow row = sheet.getRow(i);
		  
		  System.out.println(objname);
		  
		  if(row.getCell(0).getStringCellValue().equalsIgnoreCase(objname)) {
			  
			  objpath = row.getCell(1).getStringCellValue();
			  
			  System.out.println(objpath);
		  }
		  
		  System.out.println("check");
	  }
	return objpath;
	  
	  
	
}
}
