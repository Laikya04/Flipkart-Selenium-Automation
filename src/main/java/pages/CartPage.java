package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CartPage {

	WebDriver driver;

	public CartPage(WebDriver driver) {
		this.driver = driver;
	}

	// LOCATORS

	By addToCartButton = By.xpath("//*[contains(@id,'AddToCart')]/ancestor::*[name()='svg']/ancestor::div[2]");

	By cartPageTitle = By.xpath("//span[contains(text(),'Cart')]");
	By cartItemCount = By.xpath("//span[contains(@class,'_2tCjC') or contains(text(),'1')]");
	// quantity value shown between + and - buttons
	By quantityText = By.xpath(
	    "//button[normalize-space()='+' or normalize-space()='Add']/preceding-sibling::span"
	);

	By increaseQtyButton = By
			.xpath("//input[@type='text']/ancestor::div[contains(@class,'ym0YJI')]//button[normalize-space()='+']");
	By decreaseQtyButton = By.xpath(
			"//input[@type='text']/ancestor::div[contains(@class,'ym0YJI')]//button[normalize-space()='–' or normalize-space()='-']");

	By removeButton = By.xpath("//div[normalize-space()='Remove']");
	By confirmRemoveButton = By.xpath("//div[text()='Remove']/following::div[text()='Remove']");
	By emptyCartMessage = By.xpath("//*[contains(text(),'Missing Cart items?')]");
	By cartIcon = By.xpath("//span[text()='Cart']");

	// METHODS
	public void openCartPage() {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		WebElement cartIcon = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[normalize-space()='Cart']")));

		cartIcon.click();
	}

	public void clickAddToCart() {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

		By addToCartButton = By.xpath("//*[contains(@id,'AddToCart')]/ancestor::*[name()='svg']/ancestor::div[2]");

		wait.until(ExpectedConditions.presenceOfElementLocated(addToCartButton));
		wait.until(ExpectedConditions.elementToBeClickable(addToCartButton));

		driver.findElement(addToCartButton).click();
	}

	public boolean isCartPageDisplayed() {
		return driver.findElement(cartPageTitle).isDisplayed();
	}

	public boolean isProductAdded() {
		return driver.findElement(cartPageTitle).isDisplayed();
	}

	public boolean isCartItemCountUpdated() {
		return driver.findElement(cartItemCount).isDisplayed();
	}

	public void increaseQuantity() {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

		int before = Integer.parseInt(getQuantityValue());

		WebElement plus = wait.until(ExpectedConditions.elementToBeClickable(increaseQtyButton));

		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", plus);

		((JavascriptExecutor) driver).executeScript("arguments[0].click();", plus);

		wait.until(driver -> {
			int after = Integer.parseInt(getQuantityValue());
			return after > before;
		});
	}

	public void decreaseQuantity() {

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

	    WebElement minus = wait.until(ExpectedConditions.elementToBeClickable(decreaseQtyButton));

	    ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", minus);

	    int before = Integer.parseInt(getQuantityValue());

	    ((JavascriptExecutor) driver).executeScript("arguments[0].click();", minus);

	    wait.until(driver -> {
	        int after = Integer.parseInt(getQuantityValue());
	        return after < before;
	    });
	}

	public String getQuantityValue() {
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    WebElement qty = wait.until(ExpectedConditions.visibilityOfElementLocated(quantityText));
	    return qty.getText().trim();
	}

	public void removeProduct() {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

		By firstRemove = By.xpath("//div[contains(@class,'n4o2u3')]//div[normalize-space()='Remove']");

		WebElement remove1 = wait.until(ExpectedConditions.elementToBeClickable(firstRemove));

		((JavascriptExecutor) driver).executeScript("arguments[0].click();", remove1);

		By confirmRemove = By.xpath(
				"//div[text()='Remove Item']/ancestor::div[contains(@class,'J4vnPa')]//div[normalize-space()='Remove']");

		WebElement remove2 = wait.until(ExpectedConditions.elementToBeClickable(confirmRemove));

		((JavascriptExecutor) driver).executeScript("arguments[0].click();", remove2);
	}

	public boolean isCartEmpty() {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

		By emptyCartText = By.xpath("//*[normalize-space()='Missing Cart items?']");

		wait.until(ExpectedConditions.visibilityOfElementLocated(emptyCartText));

		return driver.findElements(emptyCartText).size() > 0;
	}

}