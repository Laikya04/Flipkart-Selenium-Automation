package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.JavascriptExecutor;

public class HomePage {

    WebDriver driver;

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    // Locators
    private By loginPopupCloseBtn = By.cssSelector("span[role='button']");
    private By searchBox = By.name("q");
    private By categoryLinksSection = By.xpath("(//section)[1]//a");
    private By categoryNavRole = By.xpath("//div[@role='navigation']//a");
    private By categoryImages = By.xpath("//img[contains(@src,'rukminim')]");
    private By banners = By.xpath("//img[contains(@src,'rukminim')]");

    // ------------------ Utility ------------------

    // Headless-safe scroll to top
    private void scrollToTop() {
        ((JavascriptExecutor) driver)
                .executeScript("window.scrollTo(0,0)");
    }

    // ------------------ Page Methods ------------------

    // verify home page loaded
    public boolean isHomePageLoaded() {
        return driver.getCurrentUrl().contains("flipkart.com");
    }

    // check login popup presence
    public boolean isLoginPopupDisplayed() {
        try {
            Thread.sleep(1500); // allow popup to appear
            return driver.findElements(loginPopupCloseBtn).size() > 0;
        } catch (Exception e) {
            return false;
        }
    }

    // close login popup only if present
    public void closeLoginPopupIfPresent() throws InterruptedException {
        if (isLoginPopupDisplayed()) {
            driver.findElement(loginPopupCloseBtn).click();
            Thread.sleep(1500); // slow down
        }
    }

    // search box visibility (headless-safe)
    public boolean isSearchBoxDisplayed() {
        scrollToTop(); // 🔹 REQUIRED for headless
        return driver.findElement(searchBox).isDisplayed();
    }

    public boolean areCategoriesDisplayed() {
        try {
            Thread.sleep(3000); // allow page to fully render

            // scroll once (categories sometimes load after banners)
            ((JavascriptExecutor) driver)
                    .executeScript("window.scrollBy(0,300)");

            Thread.sleep(2000);

            if (driver.findElements(categoryLinksSection).size() > 0) {
                return true;
            }

            if (driver.findElements(categoryNavRole).size() > 0) {
                return true;
            }

            if (driver.findElements(categoryImages).size() > 0) {
                return true;
            }

            return false;

        } catch (Exception e) {
            return false;
        }
    }

    public boolean areBannersDisplayed() {
        try {
            Thread.sleep(3000); // banners load
            return driver.findElements(banners).size() > 0;
        } catch (Exception e) {
            return false;
        }
    }
}