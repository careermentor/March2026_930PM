package org.xyz.auto.sd;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

public class ElementStateDemo 
{

	@Test
	public void login_page()
	{
		//WebDriver driver = new ChromeDriver();
		
		WebDriver driver = new EdgeDriver();
		
		driver.get("https://www.google.com/");
		
		driver.navigate().to("https://www.saucedemo.com/");
		
		driver.manage().window().maximize();
		
		driver.navigate().back();
		
		driver.navigate().forward();
		
		driver.navigate().refresh();
		
		
		
		WebElement enter_username = driver.findElement(By.id("user-name"));
		enter_username.sendKeys("standard_user");
		
		driver.findElement(By.name("password")).sendKeys("secret_sauce");
		
		driver.findElement(By.cssSelector("[type='submit']")).click();
		
		//driver.close();  //will close only active window
		driver.quit();  //will close all the open window
		
	}
	
}
