package com.mdsohail.ridebooking.qa.web;

import com.mdsohail.ridebooking.qa.base.Config;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

/** Sample Selenium test on Selenium's own practice form. Selenium Manager fetches chromedriver. */
public class WebSmokeTest {

    private WebDriver driver;

    @BeforeMethod
    public void openBrowser() {
        ChromeOptions options = new ChromeOptions();
        if (Boolean.parseBoolean(System.getProperty("headless", "true"))) {
            options.addArguments("--headless=new");
        }
        driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
    }

    @AfterMethod(alwaysRun = true)
    public void closeBrowser() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test(description = "Submitting the practice form shows the received message")
    public void submitForm_showsMessage() {
        driver.get(Config.get("web.url"));
        Assert.assertEquals(driver.getTitle(), "Web form");

        driver.findElement(By.name("my-text")).sendKeys("SWIFT QA");
        driver.findElement(By.cssSelector("button")).click();

        Assert.assertEquals(driver.findElement(By.id("message")).getText(), "Received!");
    }
}
