package com.OrangeHrm.PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.OrangeHrm.Generic.Initialiazation;

public class pimPageObjects extends Initialiazation{

	@FindBy(xpath="//a[.='Add Employee']")
	private WebElement addEmp;
	
	
	public pimPageObjects(WebDriver driver)
	{
		 super(driver);
	}
	
	
	public WebElement addEmpBtn()
	{
		return addEmp;
	}
	
	
	
	
}
