package com.GreenCart.tests.GreenKartTest;

import com.GreenCart.framework.base.BaseTest;
import com.GreenCart.framework.driver.DriverManager;
import com.GreenCart.framework.pages.GreenKartPages.GreenKartHomePage;
import com.GreenCart.framework.utils.Verify;
import io.qameta.allure.Description;
import org.testng.annotations.Test;

public class SearchTests extends BaseTest {

    @Test(enabled = true,description = "While searching for any product same product is getting listed")
    @Description("While searching for any product same product is getting listed")
    public void searchReturnsOnlyMatchingProducts() {
        GreenKartHomePage home = new GreenKartHomePage(DriverManager.get());
       /* home.search("Cucumber");
        Assert.assertEquals(home.getProductNames().size(), 1);*/
        var names = home.getProductNames();
        Verify.assertEquals(names.size(), 1, "Number of products shown");
        Verify.assertTrue(names.get(0).startsWith("Cucumber"),
                "First product name starts with Cucumber");
    }

}
