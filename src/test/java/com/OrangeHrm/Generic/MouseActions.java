package com.OrangeHrm.Generic;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class MouseActions {
	
	
	public static void mouseHovering(WebDriver driver, WebElement element)
	{
		Objects.actionObject(driver).moveToElement(element).perform();
	}
	
	public static void rightClick(WebDriver driver, WebElement element)
	{
		Objects.actionObject(driver).contextClick(element).perform();
	}
	
	public static void doubleClick(WebDriver driver , WebElement element)
	{
		Objects.actionObject(driver).doubleClick(element).perform();
	}
	
	public static void clickAndHold(WebDriver driver , WebElement element)
	{
		Objects.actionObject(driver).clickAndHold(element).perform();
	}
	public static void dragAndDrop(WebDriver driver , WebElement src ,WebElement dst)
	{
		Objects.actionObject(driver).dragAndDrop(src,dst).perform();
	}	
	public static void release(WebDriver driver)
	{
		Objects.actionObject(driver).release().perform();
	}
	
	

}
