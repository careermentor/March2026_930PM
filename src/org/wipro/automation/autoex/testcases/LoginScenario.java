package org.wipro.automation.autoex.testcases;

import org.testng.annotations.Test;
import org.wipro.automation.autoex.base.InitiateBrowser;
import org.wipro.automation.autoex.pages.LoginPage_PF;

public class LoginScenario extends InitiateBrowser
{

	@Test
	public void tc01_validate_login_functionality_valid_credential() throws Exception
	{
		LoginPage_PF login = new LoginPage_PF(driver);
		
		login.enter_username_textbox("it_john");
		login.enter_password_textbox("pass12345");
		login.click_checkbox();
		login.click_login_button();
		
		//because "this.driver" is null
	}
	
}
