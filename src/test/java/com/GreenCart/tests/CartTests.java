package com.GreenCart.tests;

import com.GreenCart.framework.base.BaseTest;
import com.GreenCart.framework.driver.DriverManager;
import com.GreenCart.framework.pages.CartPage;
import com.GreenCart.framework.pages.GreenKartHomePage;
import com.GreenCart.framework.utils.Verify;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.*;

import org.testng.Assert;
import org.testng.annotations.Test;
@Feature("Cart")
public class CartTests extends BaseTest {


    @Test(description="Adding Cucumber with quantity 2 puts two Cucumbers in the cart")
    @Description("Adding Cucumber with quantity 2 puts two Cucumbers in the cart")
    public void cartContainsCucumberWithQuantityTwo() {
        GreenKartHomePage home = new GreenKartHomePage(DriverManager.get());
        home.addToCart("Cucumber", 2);
        home.goToCheckout();
        CartPage cart = new CartPage(DriverManager.get());
       /* Assert.assertEquals(cart.getQuantity("Cucumber"), 2,
                "Expected Cucumber with quantity 2 in the cart");*/
        Verify.assertEquals(cart.getQuantity("Cucumber"), 2,
                "Cucumber quantity in cart");
    }
}