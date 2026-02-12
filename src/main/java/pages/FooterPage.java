package pages;

import base.DriverFactory;
import utils.WaitUtils;
import org.openqa.selenium.*;

import java.util.List;

public class FooterPage {

    WebDriver driver;

    public FooterPage() {
        this.driver = DriverFactory.getDriver();
    }

    // ===== Locators =====

    private By footerSection = By.tagName("footer");
    private By footerLinks = By.xpath("//footer//a");

    // ===== Actions / Validations =====

    public void scrollToFooter() {
        ((JavascriptExecutor) driver)
                .executeScript("window.scrollTo(0, document.body.scrollHeight)");
    }

    public boolean isFooterDisplayed() {
        WaitUtils.waitForVisible(driver, footerSection);
        return driver.findElement(footerSection).isDisplayed();
    }

    public boolean areFooterLinksDisplayed() {
        List<WebElement> links = driver.findElements(footerLinks);
        return links.size() > 0;
    }
}