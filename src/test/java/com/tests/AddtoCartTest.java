package com.tests;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.pages.CartPage;
import com.pages.CheckoutPage;
import com.pages.LoginPage;
import com.pages.ProductPage;
import com.utils.ConfigReader;
import com.utils.WaitUtils;
import com.utils.WebDriverFactory;

public class AddtoCartTest  {
	private WebDriver driver;
	private ConfigReader config;
	private WaitUtils wu;
	private LoginPage loginpage;
	private ProductPage pp;
	private CartPage cp;
	private CheckoutPage cop;
	private JavascriptExecutor js;
	//private ExtentReports extent;
  
	@BeforeMethod
    public void setUp() throws InterruptedException {
    	config = new ConfigReader();
        driver = WebDriverFactory.createDriver("chrome");
        driver.get(config.getBaseUrl()); 
        
        pp = new ProductPage(driver);
        cp = new CartPage(driver);
        cop = new CheckoutPage(driver);
        wu = new WaitUtils();
         // valid credentials
    }
    
    @Test(priority =1)
    public void testSingleitem() throws InterruptedException {
    	//ExtentTest test = extent.createTest("Single Item test");
    	loginpage = new LoginPage(driver);
    	loginpage.signintoapp();
        Thread.sleep(3000);
        loginpage.login("demouser", "testingisfun99");
        wu.waitForVisibility(driver, By.cssSelector(".shelf-item"));
    	js = (JavascriptExecutor) driver;
    	js.executeScript("window.scrollBy(0, 400)", "");
    	Thread.sleep(5000);
    	pp.addProductToCart(1);
    	System.out.println("Single item in the cart test");
    	System.out.println("Total items in the cart are: "+cp.getCartItemCount());
    	  	
    }
    @Test(priority =2)
    public void testMultipleItem() throws InterruptedException {
    	//ExtentTest test = extent.createTest("Multiple Item test");
    	loginpage = new LoginPage(driver);
    	loginpage.signintoapp();
        Thread.sleep(3000);
        loginpage.login("demouser", "testingisfun99");
        wu.waitForVisibility(driver, By.cssSelector(".shelf-item"));
    	js = (JavascriptExecutor) driver;
    	js.executeScript("window.scrollBy(0, 400)", "");
    	pp.addProductToCart(1);
    	cp.CloseCart();
    	js.executeScript("window.scrollBy(0, 200)", "");
    	pp.addProductToCart(5);
    	cp.CloseCart();
    	js.executeScript("window.scrollBy(0, 200)", "");
    	pp.addProductToCart(9);
    	System.out.println("Multiple item in the cart test");
    	System.out.println("Total items in the cart are : "+cp.getCartItemCount());
    	  	
    }
    
    @Test(priority =3)
    public void RemoveItems() throws InterruptedException {
    	//ExtentTest test = extent.createTest("Removing Item test");
    	loginpage = new LoginPage(driver);
    	loginpage.signintoapp();
        Thread.sleep(3000);
        loginpage.login("demouser", "testingisfun99");
        wu.waitForVisibility(driver, By.cssSelector(".shelf-item"));
    	js = (JavascriptExecutor) driver;
    	js.executeScript("window.scrollBy(0, 400)", "");
    	pp.addProductToCart(1);
    	cp.CloseCart();
    	js.executeScript("window.scrollBy(0, 200)", "");
    	pp.addProductToCart(5);
    	cp.CloseCart();
    	js.executeScript("window.scrollBy(0, 200)", "");
    	pp.addProductToCart(9);
    	System.out.println("Total items in the cart before removing: "+cp.getCartItemCount());
    	cp.removeItem();
    	System.out.println("Total items in the cart after removing: "+cp.getCartItemCount());
    }
   
	@AfterMethod
    public void tearDown() {
        
            driver.quit();
        
}
}	

