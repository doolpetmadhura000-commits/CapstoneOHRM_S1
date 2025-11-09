package com.Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	
	private WebDriver driver;
	@FindBy(css = "input[placeholder=\"Username\"]")WebElement userName;
	@FindBy(css = "input[placeholder=\"Password\"]")WebElement password;
	@FindBy(css = "button[type=\"submit\"]")WebElement loginbtn;
	
	public LoginPage(WebDriver d){
		  driver = d;
		  PageFactory.initElements(driver, this);  
	  }
	
	public void loginToApplication(String username, String Password) {
		userName.sendKeys(username);
		password.sendKeys(Password);
        loginbtn.click();;
    }

}
