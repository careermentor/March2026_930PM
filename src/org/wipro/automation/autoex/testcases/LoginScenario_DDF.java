package org.wipro.automation.autoex.testcases;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.wipro.automation.autoex.base.InitiateBrowser;
import org.wipro.automation.autoex.data.TestData_DDF;
import org.wipro.automation.autoex.pages.LoginPage_PF;

public class LoginScenario_DDF extends InitiateBrowser
{

	@Test(dataProvider="login",dataProviderClass=TestData_DDF.class)
	public void tc01_validate_login_functionality_valid_credential(String username, String password) throws Exception
	{
		LoginPage_PF login = new LoginPage_PF(driver);
		
		login.enter_username_textbox(username);
		login.enter_password_textbox(password);
		login.click_checkbox();
		//login.click_login_button();
		
		
	}
	

	
}
