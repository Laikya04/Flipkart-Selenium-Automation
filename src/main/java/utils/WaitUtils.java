package utils;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;

public class WaitUtils {

    // Wait until element is visible
    public static void waitForVisible(WebDriver driver, By locator) {
        new WebDriverWait(driver, Duration.ofSeconds(15))
                .until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    // Wait until text changes
    public static void waitForTextChange(WebDriver driver, By locator, String oldText) {
        new WebDriverWait(driver, Duration.ofSeconds(15))
                .until(d -> !d.findElement(locator).getText().equals(oldText));
    }

    // Wait until element is present in DOM
    public static void waitForPresence(WebDriver driver, By locator) {
        new WebDriverWait(driver, Duration.ofSeconds(15))
                .until(ExpectedConditions.presenceOfElementLocated(locator));
    }

    // Wait for page load (used in Sorting)
    public static void waitForPageLoad(WebDriver driver) {
        new WebDriverWait(driver, Duration.ofSeconds(15))
                .until(webDriver ->
                        ((JavascriptExecutor) webDriver)
                                .executeScript("return document.readyState")
                                .equals("complete"));
    }

    // Wait until element becomes stale (used in Sorting)
    public static void waitForStaleness(WebDriver driver, WebElement element) {
        new WebDriverWait(driver, Duration.ofSeconds(15))
                .until(ExpectedConditions.stalenessOf(element));
    }

    // ✅ NEW: Wait until element is clickable (REQUIRED for Cart & Product)
    public static void waitForClickable(WebDriver driver, By locator) {
        new WebDriverWait(driver, Duration.ofSeconds(15))
                .until(ExpectedConditions.elementToBeClickable(locator));
    }
}