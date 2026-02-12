package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class NavigationPage {

	WebDriver driver;
	WebDriverWait wait;

	public NavigationPage(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
	}

	By flipkartLogo = By.xpath("//a[@href='/' or contains(@title,'Flipkart')]");

	public void clickCategory(String categoryName) {

		By category = By.xpath(
				"//div[normalize-space()='" + categoryName + "']" + "/ancestor::div[contains(@class,'r-1awozwy')]");

		WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(category));

		((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
	}

	public boolean isCategoryPageDisplayed(String categoryKeyword) {

		wait.until(driver -> driver.getCurrentUrl().toLowerCase().contains(categoryKeyword.toLowerCase()));

		return driver.getCurrentUrl().toLowerCase().contains(categoryKeyword.toLowerCase());
	}

	public void clickLogo() {
		wait.until(ExpectedConditions.elementToBeClickable(flipkartLogo));
		driver.findElement(flipkartLogo).click();
	}

	public boolean isHomePageDisplayed() {
		return driver.getCurrentUrl().contains("flipkart");
	}
}