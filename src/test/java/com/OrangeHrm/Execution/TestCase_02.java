package com.OrangeHrm.Execution;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.OrangeHrm.Generic.BasePage;

public class TestCase_02  extends BasePage
{
	@Test
	public void dashBoardVerification()
	{
		String expectedResult = "Dashboard";
		String actualResult=dp.dashboardTitle().getText();
		Assert.assertEquals(actualResult, expectedResult);
		System.out.println("verification passed");
		//Assert.fail();
	}
	
}
