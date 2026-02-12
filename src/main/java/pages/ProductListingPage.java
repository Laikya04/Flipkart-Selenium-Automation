package pages;

import base.DriverFactory;
import utils.WaitUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.Select;

public class ProductListingPage {

    WebDriver driver = DriverFactory.getDriver();

    // products
    private By products = By.xpath("//div[@data-id]");

    // results text
    private By resultsText = By.cssSelector("span._Omnvo");

    // min price dropdown
    private By minPriceSelect = By.cssSelector("select.hbnjE2");

 // Brand section header
    private By brandHeader = By.xpath("//div[text()='Brand']");

    // First available brand checkbox
    private By firstBrandCheckbox = By.xpath("(//div[text()='Brand']/following::label//input[@type='checkbox'])[1]"
    );

    // clear all
    private By clearAllBtn = By.xpath("//span[text()='Clear all']");

    // scroll helper
    private void scroll(By locator) {
        WebElement el = driver.findElement(locator);
        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView({block:'center'});", el);
    }

    // JS click helper
    private void jsClick(By locator) {
        WebElement el = driver.findElement(locator);
        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].click();", el);
    }

    // product count
    public int getProductCount() {
        return driver.findElements(products).size();
    }

    // results text
    public String getResultsText() {
        return driver.findElement(resultsText).getText();
    }

    // verify products
    public boolean areProductsDisplayed() {
        WaitUtils.waitForVisible(driver, products);
        return getProductCount() > 0;
    }

    // apply price filter (₹40000)
    public void applyPriceFilter() {
        String before = getResultsText();

        scroll(minPriceSelect);

        Select select = new Select(driver.findElement(minPriceSelect));
        select.selectByVisibleText("₹40000");

        WaitUtils.waitForTextChange(driver, resultsText, before);
    }

    // apply brand filter (HP)
    public void applyBrandFilter() {

        // store result count text before filter
        String before = getResultsText();

        // expand Brand section
        WaitUtils.waitForVisible(driver, brandHeader);
        scroll(brandHeader);
        jsClick(brandHeader);

        // wait for any brand checkbox to appear
        WaitUtils.waitForPresence(driver, firstBrandCheckbox);

        // click first available brand
        scroll(firstBrandCheckbox);
        jsClick(firstBrandCheckbox);

        // wait for results to refresh
        WaitUtils.waitForTextChange(driver, resultsText, before);
    }

    // clear filters
    public void clearAllFilters() {
        String before = getResultsText();

        scroll(clearAllBtn);
        jsClick(clearAllBtn);

        WaitUtils.waitForTextChange(driver, resultsText, before);
    }
}