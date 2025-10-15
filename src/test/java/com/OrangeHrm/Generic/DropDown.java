package com.OrangeHrm.Generic;

import java.util.List;

import org.openqa.selenium.WebElement;

public class DropDown {
	
	public static void selectOptions(WebElement element,Object value)
	{
	if(value instanceof Integer)
	{
		Objects.selectObject(element).selectByIndex((Integer)value);
		}
	else {	
		try {
			 Objects.selectObject(element).selectByValue((String)value);
		} catch (Exception e) {	
			 Objects.selectObject(element).selectByVisibleText((String)value);
		}
		   	
	}
	}
	public static void deselectOptions(WebElement element,Object value)
	{
	if(value instanceof Integer)
	{
		Objects.selectObject(element).deselectByIndex((Integer)value);
		}
	else {	
		try {
			 Objects.selectObject(element).deselectByValue((String)value);
		} catch (Exception e) {	
			 Objects.selectObject(element).deselectByVisibleText((String)value);
		}	   	
	}	
	  }
	
	
	 public static List<WebElement> getOptions(WebElement element)
	  {  
		return Objects.selectObject(element).getOptions();
	  }
	

}
