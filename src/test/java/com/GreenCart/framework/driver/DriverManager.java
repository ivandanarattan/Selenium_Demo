package com.GreenCart.framework.driver;

import org.openqa.selenium.WebDriver;

public class DriverManager {

    private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    public static WebDriver get() {
        return driver.get();
    }

    public static void set(WebDriver webDriver) {
        driver.set(webDriver);
    }

    public static void quit() {
        driver.get().quit();
        driver.remove();
    }
}
