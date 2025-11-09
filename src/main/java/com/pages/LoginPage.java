package com.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.utils.WaitUtils;

public class LoginPage {
  
	private WebDriver driver;
	private WaitUtils wu;
	
	@FindBy(css= "span[id=\"signin\"]")WebElement signIn;
	
	 @FindBy(xpath = "(//*[name()=\"svg\"])[2]")WebElement usernameDD;
	@FindBy(css = "div[id=\"username\"]")WebElement usernameField;
	@FindBy(xpath = "(//*[name()=\"svg\"])[3]")WebElement passwordDD;
	@FindBy(xpath = "//*[@id=\"password\"]/div/div[1]/div[1]")WebElement passwordField;
	@FindBy(css = "button[id=\"login-btn\"]")WebElement loginBtn;
	
	public LoginPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	
	public void signintoapp() {
		wu.waitForClickable(driver, signIn);
		signIn.click();
	}
	
	public void login(String un,String pw) {

		usernameDD.click();
        WebElement usernameOption = driver.findElement(
            By.xpath("//div[@id='username']//div[text()='" + un + "']")
        );
        usernameOption.click();

        // Password
        passwordDD.click();
        WebElement passwordOption = driver.findElement(
            By.xpath("//div[@id='password']//div[text()='" + pw + "']")
        );
        passwordOption.click();

		loginBtn.click();
	}
	
	
	 public boolean isLoginSuccessful() {
	        try {
	            return driver.findElement(By.id("signin")).isDisplayed();
	        } catch (Exception e) {
	            return false;
	        }
	    }
	

}
