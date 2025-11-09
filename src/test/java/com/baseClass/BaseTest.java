package com.baseClass;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;

import com.Pages.AdminPage;
import com.Pages.LoginPage;

public class BaseTest {
	protected WebDriver driver;
	protected LoginPage login; 
	protected AdminPage admin;
	 @BeforeTest
	  public void startBrowser() {
		  driver = new ChromeDriver();
		  driver.manage().window().maximize();
		  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		  driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		  login = new LoginPage(driver);
		 
		  admin = new AdminPage(driver);  
		  
	  }

	 @AfterTest
	  public void endBrowser() {
		  driver.quit();
	  }

}
