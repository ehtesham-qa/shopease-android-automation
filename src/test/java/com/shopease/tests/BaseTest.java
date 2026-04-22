package com.shopease.tests;

import com.shopease.utils.DriverManager;
import com.shopease.utils.ExtentReportManager;
import com.shopease.pages.LoginPage;
import com.shopease.utils.TestDataLoader;
import io.appium.java_client.android.AndroidDriver;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

public abstract class BaseTest {

    protected final Logger log = LogManager.getLogger(this.getClass());
    protected AndroidDriver driver;

    @BeforeSuite(alwaysRun = true)
    public void initReport() {
        ExtentReportManager.getInstance();
    }

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        DriverManager.initDriver();
        driver = DriverManager.getDriver();
        log.info("=== Test session started ===");
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        DriverManager.quitDriver();
        log.info("=== Test session ended ===");
    }

    protected LoginPage getLoginPage() {
        return new LoginPage(driver);
    }

    // Convenience: log step to ExtentReport
    protected void logStep(String stepDescription) {
        log.info("STEP: {}", stepDescription);
        ExtentReportManager.getTest().info(stepDescription);
    }

    // Shared test data helpers
    protected String validEmail()    { return TestDataLoader.getString("users", "valid", "email");    }
    protected String validPassword() { return TestDataLoader.getString("users", "valid", "password"); }
    protected String premiumEmail()    { return TestDataLoader.getString("users", "premium", "email");    }
    protected String premiumPassword() { return TestDataLoader.getString("users", "premium", "password"); }
}
