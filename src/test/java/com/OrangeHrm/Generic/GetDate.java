package com.OrangeHrm.Generic;

import java.util.Date;

public class GetDate {

	
	public static String fetchDate()
	{
		Date d= new Date();
		String date = d.toString().replace(":","-");
		return date;
		
	}
	
	
}
