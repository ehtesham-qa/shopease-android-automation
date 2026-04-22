package com.shopease.listeners;

import com.shopease.utils.DriverManager;
import com.shopease.utils.ScreenshotUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class ScreenshotListener implements ITestListener {

    private static final Logger log = LogManager.getLogger(ScreenshotListener.class);

    @Override
    public void onTestFailure(ITestResult result) {
        if (DriverManager.getDriver() != null) {
            String testName = result.getMethod().getMethodName();
            log.info("Capturing screenshot for failed test: {}", testName);
            ScreenshotUtils.capture(DriverManager.getDriver(), testName);
        }
    }
}
