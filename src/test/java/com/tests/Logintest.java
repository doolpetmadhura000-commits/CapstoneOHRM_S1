package com.tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.Utils.ExcelUtils;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import BaseTest.DriverReportTest;

public class Logintest extends DriverReportTest{
  @DataProvider(name = "loginData")
  public Object[][] loginData(){
	String filepath = "E:\\Madhura_Selenium Demos\\CapstoneOHRM\\src\\test\\resources\\TestData\\LoginData.xlsx";
	return ExcelUtils.getData(filepath, "Sheet1");	  
  }
  @Test(dataProvider = "loginData")
  public void loginlogoutTest(String userName, String password) throws InterruptedException {
	  ExtentTest test = extent.createTest("Login Test - " + userName);
	  driver.findElement(By.name("username")).sendKeys(userName);
	  driver.findElement(By.name("password")).sendKeys(password);
	  driver.findElement(By.xpath("//button[@type='submit']")).click();
	  Thread.sleep(5000);
	  
	  String currentUrl = driver.getCurrentUrl();
	  String screenshot = takeScreenshot(userName);
	  
	  if(currentUrl.contains("dash")) {
	  Assert.assertTrue(currentUrl.contains("dashboard"));
      test.log(Status.PASS, "Login Successful for valid credentials").addScreenCaptureFromPath(screenshot);

      // Logout
      driver.findElement(By.xpath("//p[@class='oxd-userdropdown-name']")).click();
      driver.findElement(By.xpath("//a[text()='Logout']")).click();
      System.out.println("Logout Sucessful");
      test.log(Status.INFO, "Logout Successful");
	  }
      else {
    	 
    	 String errorMsg = driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[2]/div/div[1]/div[1]/p")).getText();
    	 Assert.assertTrue(errorMsg.contains("Invalid"));
    	 System.out.println("Invalid Credentials for the user: "+userName);
    	 test.log(Status.PASS, "Error message displayed for invalid credentials").addScreenCaptureFromPath(screenshot);
      }
  }
}
