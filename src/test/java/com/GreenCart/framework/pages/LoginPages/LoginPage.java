package com.GreenCart.framework.pages.LoginPages;

import com.GreenCart.framework.base.BasePage;
import com.GreenCart.framework.data.User;
import com.GreenCart.framework.pages.GreenKartPages.CartPage;
import com.GreenCart.framework.utils.Verify;
import io.qameta.allure.Step;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage  extends BasePage {

     public  LoginPage(WebDriver driver)
    {super(driver);}


    private final By username1 = By.id("username");
    By password1 = By.id("password");
    By loginButton = By.id("signInBtn");
    By DashboardHeader = By.xpath("//h1[text()='Shop Name']");

    private static final Logger log = LogManager.getLogger(LoginPage.class);

    @Step("Login as {user} user")
    public void LoginAsAdmin(User user)
    {
       driver.findElement(username1).sendKeys(user.username());
       log.info("Entered username '{}'", user.username());
       driver.findElement(password1).sendKeys(user.password());
       log.info("Entered password");
       driver.findElement(loginButton).click();


    }

    @Step("Navigation to dashboard after successful login")
    public String SuccessfulLogin()
    {
        waitForVisible(DashboardHeader);
        log.info("Navigated to dashboard after successful login");
        return driver.findElement(DashboardHeader).getText();
    }







}
