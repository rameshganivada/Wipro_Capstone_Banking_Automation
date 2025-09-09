package com.capstone.bank.listeners;

import com.aventstack.extentreports.*;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import com.capstone.bank.tests.BaseTestContext;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ExtentListener implements ITestListener {

    private static ExtentReports extent;
    private static ThreadLocal<ExtentTest> testReport = new ThreadLocal<>();

    @Override
    public void onStart(ITestContext context) {
        if (extent == null) {
            String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
            String reportPath = System.getProperty("user.dir") + "/reports/ExtentReport_" + timeStamp + ".html";

            ExtentSparkReporter spark = new ExtentSparkReporter(reportPath);
            extent = new ExtentReports();
            extent.attachReporter(spark);
        }
    }

    @Override
    public void onTestStart(ITestResult result) {
        ExtentTest test = extent.createTest(result.getMethod().getMethodName());
        testReport.set(test);
        System.out.println(" Test Started: " + result.getMethod().getMethodName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        testReport.get().pass(" Test Passed");
        System.out.println(" Test Passed: " + result.getMethod().getMethodName());
    }

    @Override
    public void onTestFailure(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        WebDriver driver = BaseTestContext.getDriver();

        // Print in console
        System.out.println(" Test Failed: " + testName);
        if (result.getThrowable() != null) {
            result.getThrowable().printStackTrace(); // full stacktrace to console
        }

        // Capture screenshot
        String screenshotPath = captureScreenshot(driver, testName);

        // Add to report
        testReport.get().fail(result.getThrowable());
        if (screenshotPath != null) {
            try {
                testReport.get().addScreenCaptureFromPath(screenshotPath);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        testReport.get().skip(" Test Skipped: " + result.getMethod().getMethodName());
        System.out.println(" Test Skipped: " + result.getMethod().getMethodName());
    }

    @Override
    public void onFinish(ITestContext context) {
        if (extent != null) {
            extent.flush();
        }
        System.out.println(" Test Suite Finished: " + context.getName());
    }

    private String captureScreenshot(WebDriver driver, String testName) {
        if (driver == null) return null;
        try {
            File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            String destPath = System.getProperty("user.dir") + "/reports/screenshots/" + testName + "_" 
                              + System.currentTimeMillis() + ".png";
            Files.createDirectories(Paths.get(System.getProperty("user.dir") + "/reports/screenshots/"));
            Files.copy(srcFile.toPath(), Paths.get(destPath));
            System.out.println("Screenshot saved: " + destPath);
            return destPath;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
