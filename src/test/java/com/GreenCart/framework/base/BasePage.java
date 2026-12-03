package com.GreenCart.framework.base;

import com.GreenCart.framework.config.ConfigManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
import java.util.stream.Collectors;

public abstract class BasePage {

    protected final WebDriver driver;
    protected final WebDriverWait wait;

    protected BasePage(WebDriver driver) {
        this.driver = driver;
        int seconds = Integer.parseInt(ConfigManager.get("explicitWaitSeconds"));
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(seconds));
    }

    protected WebElement waitForVisible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected void click(By locator) {
        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
    }

    protected void type(By locator, String text) {
        WebElement element = waitForVisible(locator);
        element.clear();
        element.sendKeys(text);
    }

    protected String getText(By locator) {
        return waitForVisible(locator).getText();
    }

    protected List<String> getTexts(By locator) {
        return wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(locator)).stream()
                .map(WebElement::getText)
                .collect(Collectors.toList());
    }
}