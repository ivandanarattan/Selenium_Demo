package com.GreenCart.framework.utils;

import com.GreenCart.framework.pages.CartPage;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

public class ScreenshotUtils {
    private static final Logger log = LogManager.getLogger(ScreenshotUtils.class);

    public static Path take(WebDriver driver, String name) {


        try {
            File source = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            Path target = Paths.get("target", "screenshots", name + ".png");
            Files.createDirectories(target.getParent());
            Files.copy(source.toPath(), target, StandardCopyOption.REPLACE_EXISTING);
            log.debug("Screenshot written to {}", target);
            return target.toAbsolutePath();
        } catch (Exception e) {
            log.warn("Could not take screenshot for {}: {}", name, e.getMessage());
            return null;
        }
    }

    public static byte[] takeBytes(WebDriver driver) {
        try {
            return ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
        } catch (Exception e) {
            log.warn("Could not take screenshot: {}", e.getMessage());
            return null;
        }
    }


}
