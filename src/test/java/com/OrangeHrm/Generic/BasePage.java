package com.OrangeHrm.Generic;

import java.io.IOException;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

import com.OrangeHrm.PageObjects.DashBoardPageObjects;
import com.OrangeHrm.PageObjects.LoginPageObjects;
import com.OrangeHrm.PageObjects.addEmpPageObjects;
import com.OrangeHrm.PageObjects.pimPageObjects;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BasePage implements ApplicationConstants{
	
	public  WebDriver driver;
	public DashBoardPageObjects dp;
	public	pimPageObjects pm;
	public addEmpPageObjects ae ;
	public LoginPageObjects lp;
	
	
	@BeforeClass
	@Parameters("browser")
	public  void launchBrowser(String browser) throws IOException
	{
		switch(browser)
		{
		case "chrome" : WebDriverManager.chromedriver().setup();
	            	driver = new ChromeDriver();
		            break ;
		case "firefox" : WebDriverManager.firefoxdriver().setup();
    	              driver = new FirefoxDriver();
                 break ;
		case "edge" : WebDriverManager.edgedriver().setup();
                 driver = new EdgeDriver();
          break ; 
		}
		driver.manage().window().maximize();
		driver.get(ReadProperty.getproperty(testUrl));
		driver.manage().timeouts().implicitlyWait(time,TimeUnit.SECONDS);
	    lp = new LoginPageObjects(driver);
		pm= new pimPageObjects(driver);	
		ae = new addEmpPageObjects(driver);
		dp = new DashBoardPageObjects(driver);
		
				
	}
     
	@BeforeMethod
	public void loginApplication() throws IOException
	{
		
		lp.enterUn().sendKeys(ReadProperty.getproperty(testUsn));
		lp.enterPsw().sendKeys(ReadProperty.getproperty(testPsw));
		lp.clickLogin().click();		
	}
	
	  @AfterMethod
	 public void logoutApplication()
	 {	
		dp.logoutMenu().click();
		dp.logoutBtn().click();	
    }
	
	  @AfterClass
	  public void closeBrowser()
	{
		driver.quit();
	}
	
	
	
}
