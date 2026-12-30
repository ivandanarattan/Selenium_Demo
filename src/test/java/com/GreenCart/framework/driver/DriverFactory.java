package com.GreenCart.framework.driver;

import com.GreenCart.framework.config.ConfigManager;
import com.GreenCart.framework.driver.DriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class DriverFactory {

    private static final Logger log = LoggerFactory.getLogger(DriverFactory.class);

    public static WebDriver create() {
        String browser = ConfigManager.get("browser");
        boolean headless = Boolean.parseBoolean(ConfigManager.get("headless"));

        WebDriver driver;
        log.info("browser initialization started");
        if (browser.equals("firefox")) {
            FirefoxOptions options = new FirefoxOptions();
            if (headless) options.addArguments("-headless");
            driver = new FirefoxDriver(options);
        } else {
            ChromeOptions options = new ChromeOptions();
            if (headless) options.addArguments("--headless=new", "--no-sandbox", "--disable-dev-shm-usage");
            driver = new ChromeDriver(options);
        }

        driver.manage().window().maximize();
        log.info(" browser launched successfully");
        DriverManager.set(driver);
        return driver;
    }
}