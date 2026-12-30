package com.GreenCart.tests.LoginTest;

import com.GreenCart.framework.base.BaseTest;
import com.GreenCart.framework.data.User;
import com.GreenCart.framework.driver.DriverManager;
import com.GreenCart.framework.pages.LoginPages.LoginPage;
import com.GreenCart.framework.utils.DataReader;
import com.GreenCart.framework.utils.Verify;
import io.qameta.allure.Description;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.time.Duration;

public class Login extends BaseTest {


    private static final Logger log = LoggerFactory.getLogger(Login.class);

    @DataProvider(name = "users")
    public Object[][] users() {
        var users = DataReader.readUsers();
        Object[][] data = new Object[users.size()][1];
        for (int i = 0; i < users.size(); i++) {
            //System.out.println("@@@@@@@@@@@@@"+users.get(i));
            data[i][0] = users.get(i);
        }
        //System.out.println(data[0][0]+ "******"+data[1][0]);
        return data;
    }

    @Test(dataProvider = "users")
    @Description("Login as admin should be  successful")
    public void loginAsAdminTest(User user)
    {

        LoginPage loginPage = new LoginPage(DriverManager.get());
        loginPage.LoginAsAdmin(user);
        System.out.println("^^^^^^^^^^^^^"+user.expectedToLogin());
        log.info("Login actions completed");
        String DashboardHeader = loginPage.SuccessfulLogin();
        Verify.assertContainsText(DashboardHeader,"Shop Name");
        log.info("Navigated to dashboard after successful login");



    }


}
