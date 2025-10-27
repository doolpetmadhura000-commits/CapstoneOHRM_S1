package BaseTest;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class DriverReportTest {
	protected WebDriver driver;
	protected ExtentReports extent;
	
  @Test
  public void f() {
  }
  @BeforeSuite
  public void setupReport() {
	  ExtentSparkReporter reporter = new ExtentSparkReporter("ExtentReport.html");
      extent = new ExtentReports();
      extent.attachReporter(reporter);
  }
  @BeforeMethod
  public void setupDriver() {
	  driver = new ChromeDriver();
	  driver.manage().window().maximize();
	  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5000));
	  driver.get("https://opensource-demo.orangehrmlive.com/");
  }
  public String takeScreenshot(String testName) {
	  TakesScreenshot ts = (TakesScreenshot) driver;
	  File temp = ts.getScreenshotAs(OutputType.FILE);
	  String path = "E:/Madhura_Selenium Demos/CapstoneOHRM/Screenshots/"+testName+".png";
	  File dest = new File(path);
	  try {
		FileHandler.copy(temp, dest);
	} catch (IOException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	return path;
  }

  @AfterMethod
  public void closeSession() {
	  driver.quit();
  }

  

  @AfterSuite
  public void flushReport() {
	  extent.flush();
  }

}
