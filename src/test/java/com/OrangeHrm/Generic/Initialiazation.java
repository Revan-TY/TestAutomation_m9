package com.OrangeHrm.Generic;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public class Initialiazation 
{	
	public Initialiazation(WebDriver driver)
	{
		PageFactory.initElements(driver,this);
	}
	
	
}
