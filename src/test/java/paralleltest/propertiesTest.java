package paralleltest;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

public class propertiesTest {
	
	WebDriver driver;
	Properties property;
	
  @Test
  public void browserlaunch() throws IOException {
	  
	  String path = System.getProperty("user.dir") + "//src//test//resources//configFiles//config.properties";
	  FileInputStream fis = new FileInputStream(new File(path));
	  
	  property = new Properties();
	  
	  property.load(fis);
	  
	  String browsername = property.getProperty("browser");
	  
	  System.out.println(browsername);
	  
	  if(browsername.equalsIgnoreCase("chrome")) {
		  
		  driver = new ChromeDriver();
		  
		  System.out.println("Chrome is launched");
		  
	  }else if(browsername.equalsIgnoreCase("chrome")){
		  
		  driver = new EdgeDriver();
		  
		  System.out.println("Edge is launched");
		
	}
	  
	  driver.get(property.getProperty("url"));
	  
	  driver.manage().window().maximize();
	  
	  
  }
}
