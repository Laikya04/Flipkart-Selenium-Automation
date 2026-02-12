package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import java.time.Duration;

public class DriverFactory {

    // Thread-safe driver
    private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    // Launch browser
    public static void initDriver() {

        ChromeOptions options = new ChromeOptions();

        // 🔹 Headless mode
        boolean headless = 
        	Boolean.parseBoolean(ConfigLoader.get("headless"));

        if (headless) {
            options.addArguments("--headless=new");
        }

        options.addArguments("--window-size=1920,1080"); // IMPORTANT
        options.addArguments("--disable-gpu");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");

        WebDriver webDriver = new ChromeDriver(options);

        // No need to maximize in headless, but safe to keep
        int waitTime =
                Integer.parseInt(ConfigLoader.get("implicitWait"));

        webDriver.manage().timeouts()
                 .implicitlyWait(Duration.ofSeconds(waitTime));

        driver.set(webDriver);
    }

    // Get driver instance
    public static WebDriver getDriver() {
        return driver.get();
    }

    // Close browser
    public static void quitDriver() {
        if (driver.get() != null) {
            driver.get().quit();
            driver.remove();
        }
    }
}