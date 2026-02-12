package pages;

import base.DriverFactory;
import utils.WaitUtils;
import org.openqa.selenium.*;

public class SessionValidationPage {

    WebDriver driver;

    public SessionValidationPage() {
        this.driver = DriverFactory.getDriver();
    }

    // Locators
    private By searchBox = By.name("q");

    // Perform refresh
    public void refreshPage() {
        driver.navigate().refresh();
    }

    // Navigate back
    public void navigateBack() {
        driver.navigate().back();
    }

    // Verify session still active
    public boolean isSessionActive() {
        WaitUtils.waitForVisible(driver, searchBox);
        return driver.findElement(searchBox).isDisplayed();
    }
    
    // performance
    public void performSearch() {
        driver.findElement(By.name("q")).sendKeys("iphone" + Keys.ENTER);
    }

}