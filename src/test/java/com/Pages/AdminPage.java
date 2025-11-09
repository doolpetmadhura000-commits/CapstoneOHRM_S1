package com.Pages;

import java.util.List;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AdminPage {
	
	private WebDriver driver;
	
	
@FindBy(xpath = "//*[@id=\"app\"]/div[1]/div[1]/aside/nav/div[2]/ul/li")List<WebElement> totalLinks;
@FindBy(linkText = "Admin")WebElement admin;
@FindBy(xpath = "//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div[1]/div[2]/form/div[1]/div/div[1]/div/div[2]/input")
WebElement byuserName;
@FindBy(xpath = "//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div[1]/div[2]/form/div[1]/div/div[2]/div/div[2]/div/div/div[2]/i")
WebElement urdropdown;
@FindBy(xpath = "//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div[1]/div[2]/form/div[1]/div/div[2]/div/div[2]/div/div[1]/div[1]")
WebElement byuserRole;
@FindBy(xpath = "//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div[1]/div[2]/form/div[1]/div/div[4]/div/div[2]/div/div/div[2]/i")
WebElement statusdd;
@FindBy(xpath="//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div[1]/div[2]/form/div[1]/div/div[4]/div/div[2]/div/div/div[1]")
WebElement selStatus;
@FindBy(css = "button[type=\"submit\"]")WebElement searchBtn;
@FindBy(xpath="//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div[2]/div[2]/div/span")WebElement totRecords;
	
	public AdminPage(WebDriver d){
		  driver = d;
		  PageFactory.initElements(driver, this);  
	  }
	public void menuItems() {
		List<WebElement> menuList = totalLinks;
		System.out.println("Total number of links: "+menuList.size());
		System.out.println("Links are:");
		for(WebElement i : menuList) {
			System.out.println(i.getText());
		}		
	}
	public void clickAdmin() {
		admin.click();
	}
	public void searchByUserName(String un) throws InterruptedException {
		byuserName.sendKeys("Admin");
		searchBtn.click();
		Thread.sleep(2000);
		System.out.println("Total records found for Admin are: "+totRecords.getText());
		driver.navigate().refresh();
	}
	public void searchByUserRole() throws InterruptedException {
		urdropdown.click();
		byuserRole.sendKeys("a",Keys.ENTER);
		searchBtn.click();
		Thread.sleep(2000);
		System.out.println("Total records found for UserRole Admin are: "+totRecords.getText());
		driver.navigate().refresh();
	}
	public void searchByStatus() throws InterruptedException {
		statusdd.click();
		selStatus.sendKeys("e",Keys.ENTER);;
		searchBtn.click();
		Thread.sleep(2000);
		System.out.println("Total records found for userstatus Enabled are: "+totRecords.getText());
		driver.navigate().refresh();
	}
	
	
	
}
