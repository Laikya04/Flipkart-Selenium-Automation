package pages;

import base.DriverFactory;
import utils.WaitUtils;
import org.openqa.selenium.*;

public class ProductDetailsPage {

    WebDriver driver;

    public ProductDetailsPage() {
        this.driver = DriverFactory.getDriver();
    }

    private By productTitle = By.xpath("(//div[string-length(normalize-space()) > 10 and not(contains(text(),'₹'))])[1]");
    private By productPrice = By.xpath("//*[contains(normalize-space(),'₹')]");
    private By productImages = By.xpath("//img[contains(@src,'rukminim2')]");
    //private By productHighlights = By.xpath("//div[normalize-space()='Product highlights']");

    // Description section (multiple layouts)
    private By productDescription =
            By.xpath(
                "//span[contains(text(),'Description')] | " +
                "//div[contains(text(),'Description')] | " +
                "//div[contains(text(),'Product Details')]"
            );

    // ===== Validations =====

    public boolean isProductDetailsPageDisplayed() {
        return driver.getCurrentUrl().contains("pid=");
    }

    public boolean isProductTitleDisplayed() {
        WaitUtils.waitForVisible(driver, productTitle);
        return driver.findElement(productTitle).isDisplayed();
    }

    public boolean isProductPriceDisplayed() {
        WaitUtils.waitForVisible(driver, productPrice);
        return driver.findElement(productPrice).isDisplayed();
    }

    public boolean areProductImagesDisplayed() {
        WaitUtils.waitForVisible(driver, productImages);
        return driver.findElements(productImages).size() > 0;
    }

    public boolean isProductDescriptionDisplayed() {
        try {
            WaitUtils.waitForVisible(driver, productDescription);
            return driver.findElement(productDescription).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}