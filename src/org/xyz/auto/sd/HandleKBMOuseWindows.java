package org.xyz.auto.sd;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class HandleKBMOuseWindows {

	WebDriver driver;

	
	@Test
	public void handleFrames() throws Exception {

		driver = new ChromeDriver();
		// code formatting - "ctrl+A" and then "ctrl+shift+f"

		// Step 2: Open URL
		driver.get("https://demoqa.com/frames");
		
		driver.manage().window().maximize();
	
		System.out.println(driver.findElement(By.xpath("//h1[text()='Frames']")).getText());
		
		
		driver.switchTo().frame("frame1");
	
		System.out.println(driver.findElement(By.xpath("//h1[text()='This is a sample page']")).getText());
		
		CaptureScreenshot.testresult(driver,"handleFrames");
		
	}

	@Test
	public void handleAlerts() throws Exception {

		driver = new ChromeDriver();
		// code formatting - "ctrl+A" and then "ctrl+shift+f"

		// Step 2: Open URL
		driver.get("https://mail.rediff.com/cgi-bin/login.cgi");
		
		driver.manage().window().maximize();
		
		driver.findElement(By.name("proceed")).click();
		
		driver.switchTo().alert().accept();
		
		CaptureScreenshot.testresult(driver,"handleAlerts");
		
	}
	
	
	@Test(enabled=false)
	public void handleMouse() {

		driver = new ChromeDriver();
		// code formatting - "ctrl+A" and then "ctrl+shift+f"

		// Step 2: Open URL
		driver.get("https://www.mphasis.com/home.html");
		
		driver.manage().window().maximize();
		
		Actions act = new Actions(driver);
		
		//act.click(driver.findElement(By.xpath("//a[text()='Our Approach']"))).perform();
		//act.doubleClick(driver.findElement(By.xpath("//a[text()='Our Approach']"))).perform();
		
		//act.contextClick(driver.findElement(By.xpath("//a[text()='Our Approach']"))).perform();
		
		act.moveToElement(driver.findElement(By.xpath("//a[text()='Industries']"))).perform();
		
		//act.click(driver.findElement(By.xpath("//span[text()=' HealthCare ']"))).perform();
		
		act.keyDown(Keys.CONTROL).click(driver.findElement(By.xpath("//span[text()=' HealthCare ']"))).keyUp(Keys.CONTROL).perform();
		
		Set<String> windowsid = driver.getWindowHandles();
		
		System.out.println(windowsid);
		
		Iterator<String> itr  =windowsid.iterator();
		
		String win1 = itr.next();
		String win2 = itr.next();
		
		driver.switchTo().window(win2);
		
		/*
		WebElement headphone = driver.findElement(By.xpath("//div[contains(@data-item,'Headphones')]"));
		
		WebElement wishlist = driver.findElement(By.id("dnd-wishlist"));
		
		act.dragAndDrop(headphone, wishlist).perform();
		*/
	}
	
	
	@Test(enabled=false)
	public void handleKeyboard() {

		driver = new ChromeDriver();
		// code formatting - "ctrl+A" and then "ctrl+shift+f"

		// Step 2: Open URL
		driver.get("https://mail.rediff.com/cgi-bin/login.cgi");
		
		driver.manage().window().maximize();
		
		Actions act = new Actions(driver);
		
		act.sendKeys("abcd").perform();
		
		act.keyDown(Keys.CONTROL).sendKeys("a").keyUp(Keys.CONTROL).sendKeys(Keys.BACK_SPACE).perform();
		
		act.sendKeys(Keys.TAB).perform();
		
		act.sendKeys("pass1234").perform();
		
		//act.sendKeys(Keys.ENTER).perform();
		
		
		
		
	}
}
