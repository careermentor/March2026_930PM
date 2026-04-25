package org.xyz.auto.sd;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class CalendarDemos {

	WebDriver driver;

	
	@Test
	public void calendar_icon() throws Exception {

		driver = new ChromeDriver();
		driver.get("https://www.booking.com/");
		driver.manage().window().maximize();
	
		Thread.sleep(2000);
		
		WebElement crossbutton = driver.findElement(By.cssSelector("[aria-label='Dismiss sign-in info.']"));
		
		crossbutton.click();
		
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//span[text()='Check-in date']")).click();
		
		driver.findElement(By.cssSelector("[aria-label='Fr 10 April 2026']")).click();
		driver.findElement(By.cssSelector("[aria-label='Sa 11 April 2026']")).click();
		
	}
	
	@Test(enabled=false)
	public void calendar_text() throws Exception {

		driver = new ChromeDriver();
		driver.get("https://practice-automation.com/calendars/");
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//input[contains(@id,'selectorenteradate')]")).sendKeys("2000-02-15");
		
		Thread.sleep(2000);
		
		Actions act = new Actions(driver);
		act.sendKeys(Keys.PAGE_DOWN).perform();
		
		driver.findElement(By.xpath("//button[text()='15']")).click();
	}
}
