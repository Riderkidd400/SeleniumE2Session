package dataDriven;

import java.net.MalformedURLException;
import java.net.URL;
import java.security.DrbgParameters.Capability;

import org.openqa.selenium.Platform;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.CapabilityType;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.Test;

public class SeleniumGrid {
	
	WebDriver driver;
	
	
  @Test
  public void remoteweb() throws MalformedURLException {
	  
	  ChromeOptions options = new  ChromeOptions();
	  
	  options.setCapability(CapabilityType.PLATFORM_NAME, Platform.WINDOWS);
	  
	  String path = "http://10.0.12.14:4444";
	  
	  driver = new RemoteWebDriver(new URL(path), options);
	  
	  driver.get("https://www.google.com/");
	  
	  driver.manage().window().maximize();
	  
	  
	  
  }
}
