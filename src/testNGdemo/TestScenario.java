package testNGdemo;

import static org.testng.Assert.assertEquals;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class TestScenario 
{

	@Test(groups="Smoke")
	public void first_testcase()
	{
		System.out.println("first_testcase");
		
	//	Assert.assertEquals(false, true); //hard assertion
		
		SoftAssert sa = new SoftAssert();
		sa.assertEquals(false, true);
		
		System.out.println("this is handle soft assertion");
		
		sa.assertAll();
		
	}
	
	@Test
	public void second_testcase()
	{
		System.out.println("second_testcase");
		
		Assert.assertEquals("Welcome", "WelCOme Java");
	}
	
	@Test(groups="Smoke")
	public void third_testcase()
	{
		System.out.println("third_testcase");
	}
	
	@Test
	public void forth_testcase()
	{
		System.out.println("forth_testcase");
	}
	
	@Test
	public void fifth_testcase()
	{
		System.out.println("fifth_testcase");
	}
	
	@Test(groups="Smoke")
	public void sixth_testcase()
	{
		System.out.println("sixth_testcase");
	}
	
}
