package org.wipro.automation.autoex.base;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.wipro.automation.autoex.utilities.ReadConfigElementFiles;

public class InitiateBrowser
{

	public WebDriver driver;
	
	
	@BeforeMethod
	public void launchbrowser() throws Exception
	{
		
		if(ReadConfigElementFiles.read_config_data("BrowserName").equalsIgnoreCase("Chrome"))
		{
			ChromeOptions options = new ChromeOptions();
			options.addArguments("--incognito");
			
			driver = new ChromeDriver(options);
		}
		
	
		else if(ReadConfigElementFiles.read_config_data("BrowserName").equalsIgnoreCase("Edge"))
		{
			driver = new EdgeDriver();
		}
		
		
		else if(ReadConfigElementFiles.read_config_data("BrowserName").equalsIgnoreCase("Safari"))
		{
			driver = new SafariDriver();
		}
		
		
		else
		{
			driver = new ChromeDriver();
		}
		
		driver.get(ReadConfigElementFiles.read_config_data("ApplicationURL"));
		
		driver.manage().window().maximize();
		
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(300));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
	}
	
	
	@AfterMethod
	public void closebrowser()
	{
		//driver.quit();
	}
	
}
