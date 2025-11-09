package com.pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.utils.WaitUtils;

public class CartPage {

	private WebDriver driver;
	private WaitUtils wu;
	
	@FindBy(xpath = "//*[@id=\"__next\"]/div/div/div[2]/span")WebElement cartBtn;
	 @FindBy(css = "span[class=\"bag__quantity\"]")WebElement cartCount;
	@FindBy(xpath = "//*[@class=\"float-cart__shelf-container\"]/div")List<WebElement> cartItems;
	@FindBy(className = "buy-btn")WebElement checkoutBtn;
	@FindBy(css = "div[class=\"float-cart__close-btn\"]")WebElement closecart;
	@FindBy(xpath = "//*[@id=\"__next\"]/div/div/div[2]/div[2]/div[2]/div/div[1]")List<WebElement> removeitem;
	public CartPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
		wu = new WaitUtils();
	}
	
	public void clickCartBtn() {
		wu.waitForClickable(driver, cartBtn);
		cartBtn.click();
	}
	
	 public int getCartItemCount() {
	        wu.waitForVisibility(driver, By.cssSelector("span[class=\"bag__quantity\"]")); // wait until count visible
	        return Integer.parseInt(cartCount.getText().trim());
	    }
	
	public void removeItem() {
		wu.waitForClickableMultiple(driver, removeitem);
		for(WebElement i : removeitem)
		i.click();
	}
	
	public void CloseCart() {
		closecart.click();
	}
	
	public void CheckOutBtn() {
		wu.waitForClickable(driver, checkoutBtn);
		checkoutBtn.click();
	}
	
	 public void proceedToCheckout() {
	        checkoutBtn.click();
	    }
	
}
