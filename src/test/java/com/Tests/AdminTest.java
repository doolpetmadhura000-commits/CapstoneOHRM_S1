package com.Tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import com.Pages.AdminPage;
import com.baseClass.BaseTest;

public class AdminTest extends BaseTest {
	
	@Test(priority = 1)
	public void loginTest() {
		//login = new LoginPage(driver);
		 login.loginToApplication("Admin", "admin123");
		 
		 Assert.assertTrue(driver.getCurrentUrl().contains("dashboard"));
		 System.out.println("Login successful and navigated to dashboard page");
		 admin = new AdminPage(driver);  
	}
	
  @Test(priority = 2)
  public void verifyLeftMenuItems() throws InterruptedException {
      
      Thread.sleep(5000);
     
     
      admin.menuItems();
  }
  @Test(priority = 3)
  public void searchByUserName() throws InterruptedException {
      
      Thread.sleep(5000);
      
      
      
      admin.clickAdmin();
      admin.searchByUserName("Admin");
  }
  @Test(priority = 4)
  public void searchByUserRole() throws InterruptedException {
      
      Thread.sleep(5000);
      
      
      admin.clickAdmin();
      admin.searchByUserRole();
  }
  @Test(priority = 5)
  public void searchByUserStatus() throws InterruptedException {
     
      Thread.sleep(5000);

      
      admin.clickAdmin();
      admin.searchByStatus();
  }
    
}
