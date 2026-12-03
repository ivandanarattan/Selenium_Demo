package com.GreenCart.framework.driver;

import com.GreenCart.framework.config.ConfigManager;
import com.GreenCart.framework.driver.DriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class DriverFactory {

    public static WebDriver create() {
        String browser = ConfigManager.get("browser");

        WebDriver driver;
        if (browser.equals("firefox")) {
            driver = new FirefoxDriver();
        } else {
            driver = new ChromeDriver();
        }

        driver.manage().window().maximize();
        DriverManager.set(driver);
        return driver;
    }
}