package org.xyz.auto.sd;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class WenElementsDemo {

	WebDriver driver;

	@Test
	public void calendar_icon() throws Exception {

		driver = new EdgeDriver();
		driver.get("https://www.automationexercise.com/");
		driver.manage().window().maximize();
		
		String actTitle = driver.getTitle();
		String ExpTitle = "Automation Exercise";
		
		Assert.assertEquals(actTitle,ExpTitle);
		
		driver.findElement(By.xpath("//a[text()=' Products']")).click();
		
		Assert.assertEquals(driver.getCurrentUrl(), "https://www.automationexercise.com/products");

	}
}
