package org.wipro.automation.autoex.data;

import org.testng.annotations.DataProvider;

public class TestData_DDF
{

	@DataProvider(name="login")
	public Object[][] data_login()
	{
		//String data1 = "user1";
		
		//Object[] data2 = {"user1","pass1"};  //1-Dimensional array
		
		Object[][] data3 = {{"user1","pass1"},{"user2","pass2"},{"user3","pass3"}};  //2-Dimensional array
		
		return data3;
		
	}
	
	
	@DataProvider(name="register")
	public Object[][] data_register()
	{
		//String data1 = "user1";
		
		//Object[] data2 = {"user1","pass1"};  //1-Dimensional array
		
		Object[][] data3 = {{"johnc","it_johnc","pass123","pass123","15"},{"DavidD","it_David","pass1234","pass1234","16"},{"Neenac","it_neena","pass12345","pass12345","17"}};  //2-Dimensional array
		
		return data3;
		
	}
}
