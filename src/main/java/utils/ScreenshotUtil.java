package utils;

import base.DriverFactory;
import org.openqa.selenium.*;

import java.io.File;
import java.nio.file.Files;

public class ScreenshotUtil {

    public static void captureScreenshot(String scenarioName) {

        WebDriver driver = DriverFactory.getDriver();

        // safety check
        if (driver == null) {
            return;
        }

        try {
            File src = ((TakesScreenshot) driver)
                    .getScreenshotAs(OutputType.FILE);

            String path = "target/screenshots/" + scenarioName + ".png";

            Files.createDirectories(new File("target/screenshots").toPath());
            Files.copy(src.toPath(), new File(path).toPath());

            System.out.println("Screenshot saved: " + path);

        } catch (Exception e) {
            System.out.println("Failed to capture screenshot");
        }
    }
}