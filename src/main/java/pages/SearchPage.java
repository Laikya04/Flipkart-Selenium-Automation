package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SearchPage {

    WebDriver driver;

    // constructor
    public SearchPage(WebDriver driver) {
        this.driver = driver;
    }

    // locators
    private By searchBox = By.name("q");
    private By searchButton = By.cssSelector("button[type='submit']");
    private By productList = By.xpath("//div[@data-id]");

    // perform search
    public void searchProduct(String product) throws InterruptedException {
        driver.findElement(searchBox).clear();
        driver.findElement(searchBox).sendKeys(product);
        Thread.sleep(1000); // slow typing
        driver.findElement(searchButton).click();
        Thread.sleep(3000); // wait for results
    }

    // check search action happened
    public boolean isSearchPerformed() {
        return driver.getCurrentUrl().contains("search");
    }

    // verify results page
    public boolean isSearchResultsPageDisplayed() {
        return driver.getCurrentUrl().contains("search");
    }

    // verify products listed
    public boolean areProductsDisplayed() {
        return driver.findElements(productList).size() > 0;
    }
}