package org.xyz.auto.sd;

import java.time.Duration;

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

public class DifferentControl {

	WebDriver driver;

	@BeforeMethod
	public void launchBrowser() {

		driver = new ChromeDriver();
		// code formatting - "ctrl+A" and then "ctrl+shift+f"

		// Step 2: Open URL
		driver.get("https://mail.rediff.com/cgi-bin/login.cgi");
		driver.manage().window().maximize();
	}

	@AfterMethod
	public void closeBrowswer() {
		//driver.quit();
	}

	@Test(enabled=true)
	public void rediff_register_page() throws Exception {

		driver.findElement(By.xpath("//a[text()='Get a new Rediffmail ID']")).click();

		driver.findElement(By.cssSelector("[placeholder='Enter your full name']")).sendKeys("David Seo");

		Select dob_day = new Select(driver.findElement(By.cssSelector("[class='day']")));

		dob_day.selectByVisibleText("12");

		dob_day.selectByVisibleText("15");

		driver.findElement(By.xpath("//label[text()='Female']")).click();
		
		Actions act = new Actions(driver);
		act.sendKeys(Keys.PAGE_DOWN).perform();
		
		driver.findElement(By.cssSelector("[type='checkbox']")).click();
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		
		//Thread.sleep(2000);
		
		
		wait.until(ExpectedConditions.textToBePresentInElement(driver.findElement(By.xpath("//label[text()='Select a Security Question']")), "Select a Security Question"));
		
		
		Select hintquestions = new Select(driver.findElement(By.xpath("//select[contains(@name,'hint')]")));
		hintquestions.selectByVisibleText("What is the name of your first school?");
		
		
		

	}

	@Test(enabled=false)
	public void rediff_login_page() {

		// Step 3: Enter Username
		WebElement username = driver.findElement(By.id("login1"));
		username.sendKeys("your_username");

		username.clear();

		username.sendKeys("it_david");

		// Step 4: Enter Password
		WebElement password = driver.findElement(By.id("password"));
		password.sendKeys("your_password");

		// Step 5: Handle Checkbox (optional)
		WebElement checkbox = driver.findElement(By.id("remember"));

		System.out.println(checkbox.isSelected());  //true
		
		checkbox.click();
		
		System.out.println(checkbox.isSelected());  //false

		// Step 6: Click Login Button
		WebElement loginBtn = driver.findElement(By.name("proceed"));
		// loginBtn.click();

		
		
		
		// Step 7: Close browser (optional)

	}
}
