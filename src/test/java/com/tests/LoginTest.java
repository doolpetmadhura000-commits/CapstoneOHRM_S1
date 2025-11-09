package com.tests;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.pages.LoginPage;
import com.utils.ConfigReader;
import com.utils.WaitUtils;
import com.utils.WebDriverFactory;

public class LoginTest {
	private WebDriver driver;
	private ConfigReader config;
	private WaitUtils wu;
	private LoginPage loginpage;
	//private ExtentReports extent;
  @BeforeMethod
  public void driverSetUp() {
	  config = new ConfigReader();
	  driver = WebDriverFactory.createDriver("Chrome");
	  driver.get(config.getBaseUrl());
	  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	  
  }
  @Test
  public void validLoginTest() {
	  //ExtentTest test = extent.createTest("Login Test");
	  loginpage = new LoginPage(driver);
	  loginpage.signintoapp();
	  loginpage.login("demouser","testingisfun99");
	  Assert.assertTrue(loginpage.isLoginSuccessful(),"Login failed with invalid credentials");
	  System.out.println("Login successful with valid credentials");	  
  }
  
  @Test
  public void invalidLoginTest() throws InterruptedException {
	  loginpage = new LoginPage(driver);
	  loginpage.signintoapp();
	  loginpage.login("test","test123");
	  Assert.assertTrue(loginpage.isLoginSuccessful(),"Login failed with invalid credentials");
	  System.out.println("Login successful with valid credentials");	  
  }
  
}
