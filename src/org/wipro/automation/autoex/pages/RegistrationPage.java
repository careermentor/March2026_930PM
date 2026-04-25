package org.wipro.automation.autoex.pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.wipro.automation.autoex.utilities.ReadConfigElementFiles;

public class RegistrationPage 
{

	WebDriver driver;
	
	public RegistrationPage(WebDriver driver) 
	{
		this.driver=driver;
	}

	public void click_login_registrer_new_rediffmail() throws Exception
	{
		driver.findElement(By.xpath(ReadConfigElementFiles.read_element_data("login_registration_link_xpath"))).click();
	}
	
	public void enter_fullname_textbox(String fname) throws Exception
	{
		driver.findElement(By.cssSelector(ReadConfigElementFiles.read_element_data("registration_fullname_css"))).sendKeys(fname);
	}
	
	public void enter_email_textbox(String email) throws Exception
	{
		driver.findElement(By.xpath(ReadConfigElementFiles.read_element_data("registration_email_xpath"))).sendKeys(email);
	}
	
	public void click_check_availaibilty() throws Exception
	{
		driver.findElement(By.cssSelector(ReadConfigElementFiles.read_element_data("registration_check_availabilty_css"))).click();
	}
	
	public void click_email_option_available() throws Exception
	{
		List<WebElement> list_email = driver.findElements(By.xpath(ReadConfigElementFiles.read_element_data("registration_emaillist_xpath")));
		
		if(driver.findElement(By.xpath("//span[text()=' Yippie! The ID you've chosen is available.']")).getText() != "Yippie! The ID you've chosen is available.")
		{
			list_email.get(1).click();
		}
		
		
	}
	
	public void enter_password_textbox(String pass) throws Exception
	{
		driver.findElement(By.cssSelector(ReadConfigElementFiles.read_element_data("registration_password_css"))).sendKeys(pass);
	}
	
	public void enter_retype_password_textbox(String pass) throws Exception
	{
		driver.findElement(By.cssSelector(ReadConfigElementFiles.read_element_data("regsitration_repassword_css"))).sendKeys(pass);
	}
	
	
	public void select_dob_day(String day) throws Exception
	{
		Select dob_day = new Select(driver.findElement(By.cssSelector(ReadConfigElementFiles.read_element_data("registration_dob_day_css"))));
		dob_day.selectByVisibleText(day);
	}
	
	
	
}
