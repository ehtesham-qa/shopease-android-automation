package com.shopease.utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.shopease.config.ConfigManager;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ExtentReportManager {

    private static final Logger log = LogManager.getLogger(ExtentReportManager.class);
    private static ExtentReports extent;
    private static final ThreadLocal<ExtentTest> extentTestThreadLocal = new ThreadLocal<>();

    private ExtentReportManager() {}

    public static ExtentReports getInstance() {
        if (extent == null) {
            synchronized (ExtentReportManager.class) {
                if (extent == null) {
                    var cfg = ConfigManager.getConfig();
                    ExtentSparkReporter spark = new ExtentSparkReporter(cfg.reportPath());
                    spark.config().setTheme(Theme.STANDARD);
                    spark.config().setDocumentTitle(cfg.reportTitle());
                    spark.config().setReportName(cfg.reportTitle());
                    spark.config().setEncoding("UTF-8");

                    extent = new ExtentReports();
                    extent.attachReporter(spark);
                    extent.setSystemInfo("Application", "ShopEase v3.4.1");
                    extent.setSystemInfo("Environment", cfg.env());
                    extent.setSystemInfo("Platform", "Android " + cfg.platformVersion());
                    extent.setSystemInfo("Device", cfg.deviceName());
                    extent.setSystemInfo("Automation", cfg.automationName());
                    log.info("ExtentReports initialised → {}", cfg.reportPath());
                }
            }
        }
        return extent;
    }

    public static void setTest(ExtentTest test) {
        extentTestThreadLocal.set(test);
    }

    public static ExtentTest getTest() {
        return extentTestThreadLocal.get();
    }

    public static void flush() {
        if (extent != null) {
            extent.flush();
            log.info("ExtentReports flushed.");
        }
    }
}
