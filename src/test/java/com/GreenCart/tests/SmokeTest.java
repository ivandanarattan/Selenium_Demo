package com.GreenCart.tests;

import com.GreenCart.framework.base.BaseTest;
import com.GreenCart.framework.driver.DriverManager;
import com.GreenCart.framework.utils.Verify;
import io.qameta.allure.Description;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SmokeTest extends BaseTest {


    @Test(enabled = true,description = "Site is opening properly")
    @Description("Site is opening properly")
    public void browserOpensTheSite() {
        /*Assert.assertTrue(DriverManager.get().getCurrentUrl().contains("rahulshettyacademy"));*/

        Verify.assertTrue(DriverManager.get().getCurrentUrl().contains("rahulshettyacademy"),"Site is opening");
    }



}
