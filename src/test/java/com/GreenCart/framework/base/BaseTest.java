package com.GreenCart.framework.base;

import com.GreenCart.framework.config.ConfigManager;
import com.GreenCart.framework.driver.DriverFactory;
import com.GreenCart.framework.driver.DriverManager;
import io.qameta.allure.Step;
import org.testng.annotations.*;



/*The dependency rule. Confirm that nothing in framework imports from tests.
 BaseTest is in framework.base and its accessors only reference framework.pages, so it should pass.
One place for each concern.
 Waits live in BasePage, browser lifecycle in DriverFactory/DriverManager, and assertions stay in tests.
  If you find a wait or a findElement call in a test, move it to a page.*/

public class BaseTest {

    @BeforeMethod
    @Step("Opening browser and site")
    public void setUp() {
        DriverFactory.create();
        DriverManager.get().get(ConfigManager.get("baseUrl"));
    }

    @AfterMethod
    @Step("Closing browser")
    public void tearDown() {
        DriverManager.quit();
    }


}
