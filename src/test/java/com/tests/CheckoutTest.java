package com.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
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

public class CheckoutTest {
	private WebDriver driver;
	private ConfigReader config;
	private WaitUtils wu;
	private LoginPage loginpage;
	private ProductPage pp;
	private CartPage cp;
	private CheckoutPage cop;
	private JavascriptExecutor js;
	private ExtentReports extent;

    @BeforeMethod
    public void setUp() throws InterruptedException {
    	config = new ConfigReader();
        driver = WebDriverFactory.createDriver("chrome");
        driver.get(config.getBaseUrl()); 
        
        pp = new ProductPage(driver);
        cp = new CartPage(driver);
        cop = new CheckoutPage(driver);
        wu = new WaitUtils();
    }
    
    @Test
    public void testSingleitem() throws InterruptedException {
    	ExtentTest test = extent.createTest("Checkout test");
    	loginpage = new LoginPage(driver);
    	loginpage.signintoapp();
        Thread.sleep(3000);
        loginpage.login("demouser", "testingisfun99");
        wu.waitForVisibility(driver, By.cssSelector(".shelf-item"));
    	js = (JavascriptExecutor) driver;
    	js.executeScript("window.scrollBy(0, 400)", "");
    	Thread.sleep(5000);
    	pp.addProductToCart(1);
    	
    	System.out.println("Total items in the cart are: "+cp.getCartItemCount());
    	cp.CheckOutBtn();
    	wu.waitForVisibility(driver, By.id("firstNameInput"));
    	cop.formFillUpfn("Madhu");
    	cop.formFillUpln("Keerthan");
    	cop.formFillUpadd("Pune");
    	cop.formFillUpstate("Maharastra");
    	cop.formFillUppc("510215");
    	cop.submitForm();
    	wu.waitForVisibility(driver, By.id("confirmation-message"));
    	cop.successMsg();
    	  	
    }
}
