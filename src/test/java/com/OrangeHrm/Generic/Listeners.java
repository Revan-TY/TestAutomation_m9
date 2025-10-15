package com.OrangeHrm.Generic;

import java.io.IOException;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class Listeners extends BasePage    implements  ITestListener 
{
	ExtentReports extentreport;
	ExtentSparkReporter sparkreporter;
	public void onStart(ITestContext context)
	{ 
		 sparkreporter= new ExtentSparkReporter("./target/report.html");
		sparkreporter.config().setDocumentTitle("Automation report");
		sparkreporter.config().setReportName("E2E testcase");
		sparkreporter.config().setTheme(Theme.DARK);
		
		 extentreport = new ExtentReports();
		extentreport.attachReporter(sparkreporter);
		extentreport.setSystemInfo("OS", "win 11");
		extentreport.setSystemInfo("Browser", "chrome");
		
		
		System.out.println("test execution started ");	
	}
	public void onTestStart(ITestResult result)
	{
		System.out.println("test  case execution started "+ result.getName() );	
	}
	public void onTestSuccess(ITestResult result)
	{
		ExtentTest test = extentreport.createTest(result.getName());
		test.log(Status.PASS,"testcase is passed "+result.getName());
		System.out.println("test  case execution passed "+ result.getName());	
	}
	
	public  void onTestFailure(ITestResult result)
	{
		ExtentTest test=extentreport.createTest(result.getName());
		test.log(Status.FAIL,"testcase is failed "+result.getName());
		try {
			TakeScreenshot.capture(driver,GetDate.fetchDate()+result.getName()+".png" );
		} catch (IOException e) {
			e.printStackTrace();
		}
		
		
		System.out.println("test case execution failed "+ result.getName());	
	}
	
	public void onTestSkipped(ITestResult result)
	{
		ExtentTest test=extentreport.createTest(result.getName());
		test.log(Status.SKIP,"testcase is skipped "+result.getName());
		System.out.println("test case execution Skipped "+ result.getName());	
	}
	
	public void onFinish(ITestContext context)
	{
		extentreport.flush();
		System.out.println("test  execution finished ");	
	}
	
	

}
