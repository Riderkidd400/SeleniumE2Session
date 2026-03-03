package dataDriven;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.Writable;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import SeleniumE2.MyRetry;
import common.utils.Utility;

public class ExtentReport {
	
	WebDriver driver;
	 ExtentReports reports;
	 ExtentSparkReporter spark;
	 ExtentTest extenttest;
	
	
  @BeforeMethod
  public void Setup() {
	  
	  driver = new ChromeDriver();
	  driver.manage().window().maximize();
	  driver.get("https://Testautomationpractice.blogspot.com/");
  }
  
  @BeforeTest
  
  public void ExtentreportCreation() {
	  
	  reports = new ExtentReports();
	  
	  spark = new ExtentSparkReporter("test-output/sparkreport.html");
	  
	  reports.attachReporter(spark);
	  
	  
  }
  
  @Test()
  public void Test1_radiobutton() {
	  
	  extenttest = 	reports.createTest("1.Radio Button");
	 
	WebElement Gender =  driver.findElement(By.xpath("//*[@id=\"male\"]"));
	  
	  if(!Gender.isSelected()) {
		  
		  Gender.click();
	  }
  }
  
  @Test(retryAnalyzer = MyRetry.class)
  public void Test2_checkbox() {
	  
	  extenttest = 	reports.createTest("2.Check Box");
	  
	  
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
  
  @AfterMethod
  
  public void test(ITestResult result) throws IOException {
	  
	  
	  if(result.getStatus() == result.FAILURE || result.getStatus() == result.SUCCESS ) {
		  
		  extenttest.log(Status.FAIL, result.getThrowable().getMessage());
		  extenttest.log(Status.PASS, result.getThrowable().getMessage());
		  
		  String path = Utility.Screenshot(driver);
		  
		  extenttest.fail(MediaEntityBuilder.createScreenCaptureFromPath(path).build());
		  extenttest.pass(MediaEntityBuilder.createScreenCaptureFromPath(path).build());
		  
		  
	  }
	  
	  
  }
  
 @AfterTest
  
  public void finish() {
	 
	 reports.flush();
	  
  }
  
}
