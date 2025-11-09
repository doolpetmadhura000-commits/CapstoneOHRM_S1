package com.utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class WebDriverFactory {
	
	 public static WebDriver createDriver(String browserName) {
	        WebDriver driver = null;
	        switch (browserName.toLowerCase()) {
	            case "chrome":
	                driver = new ChromeDriver();
	                break;
	            case "firefox":
	                driver = new FirefoxDriver();
	                break;
	            case "edge":
	                driver = new EdgeDriver();
	                break;
	            default:
	                throw new IllegalArgumentException("Browser not supported: " + browserName);
	        }
	        driver.manage().window().maximize();
	        return driver;

}
}
