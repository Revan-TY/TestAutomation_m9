package com.OrangeHrm.Generic;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ReadProperty implements ApplicationConstants{

	public static String getproperty(String key) throws IOException
	{
		FileInputStream fis = new FileInputStream(propertypath);
		Properties p = new Properties();
		p.load(fis);
	    String value = p.getProperty(key);
		return value;
	}
	
	
	
	
}
