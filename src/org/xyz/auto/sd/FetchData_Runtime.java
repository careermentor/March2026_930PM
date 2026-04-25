package org.xyz.auto.sd;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class FetchData_Runtime {

	WebDriver driver;

	
	@Test
	public void calendar_icon() throws Exception {

		driver = new EdgeDriver();
		driver.get("https://www.saucedemo.com/");
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(600));  
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.manage().window().maximize();
		
		Assert.assertEquals(driver.findElement(By.cssSelector("[class='login_logo']")).getText(), "Swag Labs");
		
		Assert.assertEquals(driver.findElement(By.id("user-name")).getAttribute("placeholder"), "Username");
		
		driver.findElement(By.id("user-name")).sendKeys("standard_user");
		
		Assert.assertEquals(driver.findElement(By.id("password")).getAttribute("placeholder"), "Password");
		
		driver.findElement(By.id("password")).sendKeys("secret_sauce");
		
		Assert.assertEquals(driver.findElement(By.id("login-button")).getAttribute("value"), "Login");
		
		System.out.println(driver.findElement(By.id("login-button")).getLocation());
		
		System.out.println(driver.getPageSource());
		
		driver.findElement(By.id("login-button")).click();
		
		
		
		//Thread.sleep(2000);
		
		List<WebElement> productlist = driver.findElements(By.cssSelector("[class='inventory_item_name ']"));
		
		System.out.println(productlist.size());
		
		for(WebElement list: productlist)
		{
			System.out.println(list.getText());
		}
		
	/*
		System.out.println(productlist.get(0).getText());
		System.out.println(productlist.get(1).getText());
		System.out.println(productlist.get(2).getText());
		System.out.println(productlist.get(3).getText());
		System.out.println(productlist.get(4).getText());
		System.out.println(productlist.get(5).getText());
		
		//productlist.get(1).click();
		*/
		
	
		}
}
