package com.Tests;


import org.testng.Assert;
import org.testng.annotations.Test;
import com.Pages.LoginPage;
import com.baseClass.BaseTest;

public class LoginTest extends BaseTest{
	
  @Test
  public void adminLogin() {
	  login = new LoginPage(driver);
	  login.loginToApplication("Admin", "admin123");
	  Assert.assertTrue(driver.getCurrentUrl().contains("dashboard"));
	  System.out.println("Login is successful and navigated to Dashboard");
  }
 
}
