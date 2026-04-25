package org.wipro.automation.autoex.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.wipro.automation.autoex.utilities.ReadConfigElementFiles;

public class LoginPage 
{

	WebDriver driver;
	
	public LoginPage(WebDriver driver) 
	{
		this.driver=driver;
		
		PageFactory.initElements(driver, this);
	}

	public void enter_username_textbox(String uname) throws Exception
	{
		driver.findElement(By.id(ReadConfigElementFiles.read_element_data("login_username_id"))).sendKeys(uname);
	}
	
	public void enter_password_textbox(String pass) throws Exception
	{
		driver.findElement(By.name(ReadConfigElementFiles.read_element_data("login_password_name"))).sendKeys(pass);
	}
	
	public void click_checkbox() throws Exception
	{
		driver.findElement(By.cssSelector(ReadConfigElementFiles.read_element_data("login_checkbox_css"))).click();
	}
	
	public void click_login_button() throws Exception
	{
		driver.findElement(By.xpath(ReadConfigElementFiles.read_element_data("login_loginbttn_xpath"))).click();
	}
	
}
