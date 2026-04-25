package org.wipro.automation.autoex.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.wipro.automation.autoex.utilities.ReadConfigElementFiles;

public class ProductPage 
{

	WebDriver driver;
	
	public ProductPage(WebDriver driver) 
	{
		this.driver=driver;
	}

	
	public void click_product_menu() throws Exception
	{
		driver.findElement(By.xpath(ReadConfigElementFiles.read_element_data("home_product_menu_xpath"))).click();
	}
	
	
	public void enter_searchProductName_textbox(String productname) throws Exception
	{
		driver.findElement(By.id(ReadConfigElementFiles.read_element_data("product_searchProduct_id"))).sendKeys(productname);
	}
	
	
	
	
	public void click_searchProduct_button() throws Exception
	{
		driver.findElement(By.id(ReadConfigElementFiles.read_element_data("product_searchProduct_button_id"))).click();
	}
	
}
