package org.xyz.auto.sd;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

public class FirstAutomation 
{

	@Test
	public void login_page()
	{
		//WebDriver driver = new ChromeDriver();
		
		WebDriver driver = new EdgeDriver();
		
		
		driver.navigate().to("https://www.saucedemo.com/");
		
		driver.manage().window().maximize();
		
		
		WebElement enter_username = driver.findElement(By.id("user-name"));
		enter_username.sendKeys("standard_user");
		
		driver.findElement(By.name("password")).sendKeys("cvbaskvbjaks");
		
		
		System.out.println(driver.findElement(By.cssSelector("[type='submit']")).isEnabled());
		
		driver.findElement(By.cssSelector("[type='submit']")).click();
		
		System.out.println(driver.findElement(By.cssSelector("[data-test='error']")).isDisplayed());
		
		//driver.close();  //will close only active window
		//driver.quit();  //will close all the open window
		
	}
	
}
