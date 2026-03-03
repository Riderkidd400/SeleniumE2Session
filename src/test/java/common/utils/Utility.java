package common.utils;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Utility {
	
	public static String Screenshot(WebDriver driver) throws IOException {
		
		TakesScreenshot ss = (TakesScreenshot)driver;
		  
		  File srcfile = ss.getScreenshotAs(OutputType.FILE);
		  
		 String filepath = System.getProperty("user.dir") + "/screenshots/" + System.currentTimeMillis() + ".png";
		  
		  FileUtils.copyFile(srcfile, new File(filepath));
		  
		  
		return filepath;
		  
		  
	  }

}
