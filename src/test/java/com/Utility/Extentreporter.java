package com.Utility;



import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class Extentreporter {
    private static ExtentReports extent;

    public static ExtentReports createInstance(String filename) {
        ExtentSparkReporter reporter = new ExtentSparkReporter(filename);
        reporter.config().setReportName("API Automation Report");
        reporter.config().setDocumentTitle("API Test Results");

        extent = new ExtentReports();
        extent.attachReporter(reporter);
        extent.setSystemInfo("Tester", "Madhura");
        extent.setSystemInfo("Environment", "QA");
        return extent;
    }
}