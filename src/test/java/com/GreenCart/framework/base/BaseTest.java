package com.GreenCart.framework.base;

import com.GreenCart.framework.config.ConfigManager;
import com.GreenCart.framework.driver.DriverFactory;
import com.GreenCart.framework.driver.DriverManager;
import io.qameta.allure.Step;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.annotations.*;



/*The dependency rule. Confirm that nothing in framework imports from tests.
 BaseTest is in framework.base and its accessors only reference framework.pages, so it should pass.
One place for each concern.
 Waits live in BasePage, browser lifecycle in DriverFactory/DriverManager, and assertions stay in tests.
  If you find a wait or a findElement call in a test, move it to a page.*/

public class BaseTest {

    private static final Logger log = LoggerFactory.getLogger(BaseTest.class);

    @BeforeMethod
    @Parameters("appURL")
    @Step("Opening browser and site")
    public void setUp(String appURL) {
        DriverFactory.create();
        //System.out.println(ConfigManager.get("baseUrl")+appURL);
        DriverManager.get().get((ConfigManager.get("baseUrl")+appURL));
        log.info("Opening site");
    }

    @AfterMethod
    @Step("Closing browser")
    public void tearDown() {
        log.info("Browser closing");
        DriverManager.quit();
        log.info("Browser closed successfully");
    }


}
