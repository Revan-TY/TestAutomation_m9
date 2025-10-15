package com.OrangeHrm.Execution;


import org.testng.annotations.Test;

import com.OrangeHrm.Generic.BasePage;

public class TestCase_01 extends BasePage 
{
	@Test
    public void addEmp()
    { 
    	  dp.pimBtn().click();
    	  pm.addEmpBtn().click();
    	  ae.firstName().sendKeys("admin");
    	  ae.middleName().sendKeys("admin12");
    	  ae.lastName().sendKeys("sachin");
    	  ae.saveBtn().click();
    	
    	   // Assert.fail();
    	
    }
	
	
}
