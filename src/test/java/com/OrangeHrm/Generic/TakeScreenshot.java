package com.OrangeHrm.Generic;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;

public class TakeScreenshot implements ApplicationConstants{
	public 	static TakesScreenshot ts;
	public static void capture(WebDriver driver, String path) throws IOException
	{
		 ts = Objects.CaptureScreenShot(driver);
		File temp = ts.getScreenshotAs(OutputType.FILE);
		File perm= new File(screenshotpath+path);
		FileHandler.copy(temp, perm);
		
	}
	
	
}
