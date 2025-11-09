package com.pages;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProductPage {

	private WebDriver driver;
	
	@FindBy(css = "div[class=\"shelf-item\"]")List<WebElement> productList;
	@FindBy(xpath = "//*[@class=\"shelf-item\"]//div[4]")List<WebElement> addtocartBtn;
	
	public ProductPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }
	
	public int getProductCount() {
        return productList.size();
    }

    public void addProductToCart(int index) {
        addtocartBtn.get(index).click();
    }
	
}
