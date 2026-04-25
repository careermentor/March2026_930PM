package org.wipro.automation.autoex.testcases;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;
import org.wipro.automation.autoex.base.InitiateBrowser;
import org.wipro.automation.autoex.pages.RegistrationPage;

public class RegistrationScenario extends InitiateBrowser
{

	@Test
	public void tc02_validate_register_functionality_valid_credential() throws Exception
	{
		RegistrationPage reg = new RegistrationPage(driver);
		
		reg.click_login_registrer_new_rediffmail();
		reg.enter_fullname_textbox("Sudha M");
		reg.enter_email_textbox("sudha1234");
		reg.click_check_availaibilty();
		
		//WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		
		//wait.until(ExpectedConditions.textToBePresentInElement(driver.findElement(By.cssSelector("[class='info']")), "Sorry, the ID that you are looking for is taken."));
		
		
		reg.click_email_option_available();
		
		
		reg.enter_password_textbox("pass1234");
		reg.enter_retype_password_textbox("pass1234");
		
		reg.select_dob_day("10");
		
	}
	
}
