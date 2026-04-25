package org.wipro.automation.autoex.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.wipro.automation.autoex.utilities.ReadConfigElementFiles;

public class LoginPage_PF 
{

	WebDriver driver;
	
	public LoginPage_PF(WebDriver driver) 
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(id="login1")
	WebElement username_textbox;
	
	@FindBy(name="passwd")
	WebElement password_textbox;
	
	@FindBy(css="[type='checkbox']")
	WebElement checkbox_checked;
	
	@FindBy(xpath="//button[text()='Log In']")
	WebElement click_login;
	
	

	public void enter_username_textbox(String uname) throws Exception
	{
		//WebElement username_textbox = driver.findElement(By.id(ReadConfigElementFiles.read_element_data("login_username_id")));
		username_textbox.sendKeys(uname);
	}
	
	public void enter_password_textbox(String pass) throws Exception
	{
		password_textbox.sendKeys(pass);
	}
	
	public void click_checkbox() throws Exception
	{
		checkbox_checked.click();
	}
	
	public void click_login_button() throws Exception
	{
		click_login.click();
	}
	
}
