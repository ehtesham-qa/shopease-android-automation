package com.shopease.listeners;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.shopease.utils.ExtentReportManager;
import com.shopease.utils.ScreenshotUtils;
import com.shopease.utils.DriverManager;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class ExtentReportListener implements ITestListener {

    private static final Logger log = LogManager.getLogger(ExtentReportListener.class);

    @Override
    public void onTestStart(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        String description = result.getMethod().getDescription();
        log.info("▶ Starting test: {}", testName);

        ExtentTest test = ExtentReportManager.getInstance()
                .createTest(testName, description != null ? description : "")
                .assignCategory(result.getTestClass().getName().replaceAll(".*\\.", ""))
                .assignAuthor("Ehtesham - QA");

        ExtentReportManager.setTest(test);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        log.info("✔ PASS: {}", result.getMethod().getMethodName());
        ExtentReportManager.getTest().log(Status.PASS, "Test passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        log.error("✘ FAIL: {} → {}", testName, result.getThrowable().getMessage());

        ExtentTest test = ExtentReportManager.getTest();
        test.log(Status.FAIL, result.getThrowable());

        // Attach screenshot on failure
        if (DriverManager.getDriver() != null) {
            String screenshotPath = ScreenshotUtils.capture(DriverManager.getDriver(), testName);
            if (screenshotPath != null) {
                test.addScreenCaptureFromPath(screenshotPath, "Failure screenshot");
            }
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        log.warn("⚠ SKIP: {}", result.getMethod().getMethodName());
        ExtentReportManager.getTest().log(Status.SKIP, result.getThrowable());
    }

    @Override
    public void onFinish(ITestContext context) {
        ExtentReportManager.flush();
    }
}
