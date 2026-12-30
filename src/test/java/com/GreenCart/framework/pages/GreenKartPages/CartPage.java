package com.GreenCart.framework.pages.GreenKartPages;

import com.GreenCart.framework.base.BasePage;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import java.util.List;
import java.util.Locale;

public class CartPage extends BasePage {

    private static final Logger log = LogManager.getLogger(CartPage.class);

    private final By productNames = By.cssSelector("#productCartTables tbody tr td:nth-child(2) p");

    public CartPage(WebDriver driver) {
        super(driver);
    }

    @Step("Get item names")
    public List<String> getItemNames() {
        return driver.findElements(productNames).stream()
                .map(WebElement::getText)
                .toList();
    }
    @Step("Get quantity of {productName}")
    /* Returns the quantity shown for the named item, or -1 if it isn't in the cart. */
    public int getQuantity(String productName) {
        for (WebElement name : driver.findElements(productNames)) {
            if (name.getText().toLowerCase(Locale.ROOT)
                    .contains(productName.toLowerCase(Locale.ROOT))) {
                String value = name.findElement(By.xpath("./ancestor::tr/td[3]/p"))
                        .getText().trim();
                return Integer.parseInt(value);
            }
        }
        return -1;
    }
}