package pages;

import base.DriverFactory;
import utils.WaitUtils;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.NoSuchElementException;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class SortingPage {

    WebDriver driver;

    public SortingPage() {
        this.driver = DriverFactory.getDriver();
    }

    // ===== Locators =====
    private By sortLowToHigh = By.xpath("//div[text()='Price -- Low to High']");
    private By sortHighToLow = By.xpath("//div[text()='Price -- High to Low']");
    private By sortPopularity = By.xpath("//div[text()='Popularity']");

    private By productCards = By.xpath("//div[@data-id]");
    private By productPrice = By.xpath(".//div[contains(@class,'_30jeq3')]");

    // ===== Helpers =====
    private void jsClick(By locator) {
        WebElement element = driver.findElement(locator);
        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView({block:'center'});", element);
        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].click();", element);
    }

    private void waitForProducts() {
        WaitUtils.waitForPresence(driver, productCards);
        ((JavascriptExecutor) driver).executeScript("window.scrollBy(0,800);");
    }

    // ===== Actions =====
    public void sortByLowToHigh() {
        WaitUtils.waitForVisible(driver, sortLowToHigh);
        jsClick(sortLowToHigh);
        waitForProducts();
    }

    public void sortByHighToLow() {
        WaitUtils.waitForVisible(driver, sortHighToLow);
        jsClick(sortHighToLow);
        waitForProducts();
    }

    public void sortByPopularity() {
        WaitUtils.waitForVisible(driver, sortPopularity);
        jsClick(sortPopularity);
        waitForProducts();
    }

    // ===== Data (NO stale references) =====
    public List<Integer> getProductPrices() {

        WaitUtils.waitForPresence(driver, productCards);

        List<Integer> prices = new ArrayList<>();
        List<WebElement> cards = driver.findElements(productCards);

        for (int i = 0; i < cards.size(); i++) {
            try {
                // 🔥 RE-FETCH CARD EVERY TIME (stale-safe)
                WebElement card = driver.findElements(productCards).get(i);
                WebElement priceEl = card.findElement(productPrice);

                String text = priceEl.getText()
                        .replace("₹", "")
                        .replace(",", "")
                        .trim();

                if (!text.isEmpty()) {
                    prices.add(Integer.parseInt(text));
                }
            } catch (StaleElementReferenceException | NoSuchElementException ignored) {
            }
        }
        return prices;
    }

    // ===== Validations =====
    public boolean isSortedAscending() {
        List<Integer> actual = getProductPrices();
        List<Integer> sorted = new ArrayList<>(actual);
        Collections.sort(sorted);
        return actual.equals(sorted);
    }

    public boolean isSortedDescending() {
        List<Integer> actual = getProductPrices();
        List<Integer> sorted = new ArrayList<>(actual);
        sorted.sort(Collections.reverseOrder());
        return actual.equals(sorted);
    }

    public boolean areProductsVisible() {
        return driver.findElements(productCards).size() > 0;
    }
}