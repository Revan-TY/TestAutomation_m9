package com.OrangeHrm.Generic;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class Objects {

	
	public static Actions actionObject(WebDriver driver)
	{
		Actions act = new Actions(driver);
		return act;
	}
	
	public static Select selectObject(WebElement element)
	{
		Select s = new Select(element);
		return s;
	}
	
	public static  TakesScreenshot CaptureScreenShot(WebDriver driver)
	{
		TakesScreenshot ts =  (TakesScreenshot)driver;
		return ts;
	}
	
	
	public static  JavascriptExecutor javaScriptExecutor(WebDriver driver)
	{
		JavascriptExecutor js =  (JavascriptExecutor)driver;
		return js;
	}
	
	
	
	
}
