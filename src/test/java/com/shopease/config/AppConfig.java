package com.shopease.config;

import org.aeonbits.owner.Config;
import org.aeonbits.owner.Config.LoadPolicy;
import org.aeonbits.owner.Config.LoadType;
import org.aeonbits.owner.Config.Sources;

@LoadPolicy(LoadType.MERGE)
@Sources({
    "system:properties",
    "classpath:config/config.properties"
})
public interface AppConfig extends Config {

    @Key("appium.server.url")
    @DefaultValue("http://127.0.0.1:4723")
    String appiumServerUrl();

    @Key("device.name")
    @DefaultValue("Pixel_7_Pro")
    String deviceName();

    @Key("device.udid")
    String deviceUdid();

    @Key("platform.name")
    @DefaultValue("Android")
    String platformName();

    @Key("platform.version")
    @DefaultValue("14")
    String platformVersion();

    @Key("automation.name")
    @DefaultValue("UiAutomator2")
    String automationName();

    @Key("app.package")
    String appPackage();

    @Key("app.activity")
    String appActivity();

    @Key("app.path")
    String appPath();

    @Key("implicit.wait")
    @DefaultValue("10")
    int implicitWait();

    @Key("explicit.wait")
    @DefaultValue("15")
    int explicitWait();

    @Key("page.load.timeout")
    @DefaultValue("30")
    int pageLoadTimeout();

    @Key("env")
    @DefaultValue("staging")
    String env();

    @Key("base.api.url")
    String baseApiUrl();

    @Key("report.title")
    @DefaultValue("ShopEase Android Automation Report")
    String reportTitle();

    @Key("report.path")
    @DefaultValue("reports/extent-report.html")
    String reportPath();

    @Key("screenshots.path")
    @DefaultValue("reports/screenshots/")
    String screenshotsPath();

    @Key("retry.count")
    @DefaultValue("1")
    int retryCount();
}
