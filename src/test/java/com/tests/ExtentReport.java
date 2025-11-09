package com.tests;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReport {
	private ExtentReports extent;
	 @BeforeSuite
	  public void setupReport() {
		  ExtentSparkReporter reporter = new ExtentSparkReporter("ExtentReport.html");
	      extent = new ExtentReports();
	      extent.attachReporter(reporter);
	  }
	 
	 @AfterSuite
	  public void flushReport() {
		  extent.flush();
	  }
}
