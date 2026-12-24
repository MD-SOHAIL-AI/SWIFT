package com.mdsohail.ridebooking.qa.base;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.io.File;
import java.net.MalformedURLException;
import java.net.URI;
import java.time.Duration;

/** Starts a fresh Android session with the app for each test and closes it after. */
public abstract class BaseMobileTest {

    protected AndroidDriver driver;
    protected WebDriverWait wait;

    @BeforeMethod
    public void startApp() throws MalformedURLException {
        UiAutomator2Options options = new UiAutomator2Options()
                .setDeviceName(Config.get("device.name"))
                .setAppPackage(Config.get("app.package"))
                .setAppActivity(Config.get("app.activity"))
                .setNewCommandTimeout(Duration.ofSeconds(60));

        File apk = new File(Config.get("app.path"));
        if (apk.exists()) {
            options.setApp(apk.getAbsolutePath());
        }

        driver = new AndroidDriver(URI.create(Config.get("appium.url")).toURL(), options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @AfterMethod(alwaysRun = true)
    public void stopApp() {
        if (driver != null) {
            driver.quit();
        }
    }

    /** Finds a view by its Android resource id, e.g. "bookRideButton". */
    protected WebElement byId(String id) {
        By locator = AppiumBy.id(Config.get("app.package") + ":id/" + id);
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }
}
