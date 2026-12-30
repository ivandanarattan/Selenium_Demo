package com.GreenCart.framework.pages.GreenKartPages;

import com.GreenCart.framework.base.BasePage;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.List;

public class GreenKartHomePage extends BasePage {
    private final Logger log = LogManager.getLogger(GreenKartHomePage.class);
    private final By searchBox = By.cssSelector(".search-keyword");
    private final By productNames = By.cssSelector("h4.product-name");
    private final By productCards = By.cssSelector("div.product");
    private final By incrementButton = By.cssSelector("a.increment");
    private final By addToCartButton = By.cssSelector("div.product-action button");
    private final By cartIcon = By.cssSelector(".cart-icon");
    private final By proceedToCheckoutButton = By.cssSelector(".cart-preview button");
    private final By cartTable = By.id("productCartTables");

    public GreenKartHomePage(WebDriver driver) {
        super(driver);
    }

    @Step("Search for '{term}'")
    public GreenKartHomePage search(String term) {
        type(searchBox, term);
        log.info("Searching for '{}'", term);
        return this;
    }
    @Step("Read product names")
    public List<String> getProductNames() {

        return getTexts(productNames);
    }

    /** Adds the named product to the cart with the given quantity. */
    @Step("Add {quantity} x {productName} to cart")
    public GreenKartHomePage addToCart(String productName, int quantity) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(productCards));
        WebElement card = findProductCard(productName);

        for (int i = 1; i < quantity; i++) {
            card.findElement(incrementButton).click();
        }
        card.findElement(addToCartButton).click();
        return this;
    }

    /** Opens the cart preview and proceeds to the checkout page. */
    @Step("Open cart and proceed to checkout")
    public void goToCheckout() {
        click(cartIcon);
        click(proceedToCheckoutButton);
        wait.until(ExpectedConditions.visibilityOfElementLocated(cartTable));
    }

    private WebElement findProductCard(String productName) {
        return driver.findElements(productCards).stream()
                .filter(card -> card.findElement(By.cssSelector("h4.product-name"))
                        .getText().contains(productName))
                .findFirst()
                .orElseThrow(() -> new NoSuchElementException("Product not found: " + productName));
    }
}