package com.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CheckoutPage {

	private WebDriver driver;
	@FindBy(id = "firstNameInput")WebElement firstName;
	@FindBy(id = "lastNameInput")WebElement lastName;
	@FindBy(id = "addressLine1Input")WebElement address;
	@FindBy(id = "provinceInput")WebElement state;
	@FindBy(id = "postCodeInput")WebElement postCode;
	@FindBy(id = "checkout-shipping-continue")WebElement submitBtn;
	@FindBy(id = "confirmation-message")WebElement confirmMsg;
	
	public CheckoutPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver,this);
	}
	
	public void formFillUpfn(String firstname) {
		firstName.sendKeys(firstname);
	}
	public void formFillUpln(String lastname) {
		lastName.sendKeys(lastname);
	}
	public void formFillUpadd(String add) {
		address.sendKeys(add);
	}
	public void formFillUpstate(String St) {
		state.sendKeys(St);
	}
	public void formFillUppc(String PC) {
		postCode.sendKeys(PC);
	}
	
	public void submitForm() {
		submitBtn.click();
	}
	public void successMsg() {
		System.out.println("Success Message: "+confirmMsg.getText());
	}
	
}
