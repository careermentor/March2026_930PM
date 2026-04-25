package org.wipro.automation.autoex.testcases;

import org.testng.annotations.Test;
import org.wipro.automation.autoex.base.InitiateBrowser;
import org.wipro.automation.autoex.pages.ProductPage;

public class ProductScenario extends InitiateBrowser
{

	@Test
	public void Test_Case_9_Search_Product() throws Exception
	{
		ProductPage product = new ProductPage(driver);
		
		product.click_product_menu();
		product.enter_searchProductName_textbox("summer white top");
		
		product.click_searchProduct_button();
		
		
	}
	
}
