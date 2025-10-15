package com.OrangeHrm.PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.OrangeHrm.Generic.Initialiazation;

public class DashBoardPageObjects extends Initialiazation{

	@FindBy(xpath="//img[@alt='profile picture' and @class='oxd-userdropdown-img']")
	private WebElement logoutMenu;
	@FindBy(xpath="//a[.='Logout']")
	private WebElement logoutBtn;
	@FindBy(xpath="//span[text()='PIM']")
	private WebElement pimbtn;
	@FindBy(xpath="//h6[.='Dashboard']")
	private WebElement dashboardTitle;
	
	 public DashBoardPageObjects(WebDriver driver)
	{
		 super(driver);
	}
		
	public WebElement logoutMenu()
	{
		return logoutMenu;
	}
	
	public WebElement logoutBtn()
	{
		return logoutBtn;
	}

	public WebElement pimBtn()
	{
		return pimbtn;
	}
	public WebElement dashboardTitle()
	{
		return dashboardTitle;
	}
}