package stepdefinitions;

import io.cucumber.java.en.*;
import org.testng.Assert;
import pages.ProductDetailsPage;
import base.DriverFactory;
import org.openqa.selenium.*;

import java.util.Set;

public class ProductDetailsSteps {

    ProductDetailsPage productDetails;

    @When("user clicks on a product")
    public void user_clicks_on_a_product() {

        WebDriver driver = DriverFactory.getDriver();

        // Click first product safely
        WebElement firstProduct =
                driver.findElement(By.xpath("(//div[@data-id])[1]"));
        firstProduct.click();

        // Switch to new tab
        Set<String> windows = driver.getWindowHandles();
        for (String win : windows) {
            driver.switchTo().window(win);
        }

        productDetails = new ProductDetailsPage();
    }

    @Then("product details page should be displayed")
    public void product_details_page_should_be_displayed() {
        Assert.assertTrue(
                productDetails.isProductDetailsPageDisplayed(),
                "Product details page not opened"
        );
    }

    @Then("product title should be displayed")
    public void product_title_should_be_displayed() {
        Assert.assertTrue(
                productDetails.isProductTitleDisplayed(),
                "Product title not displayed"
        );
    }

    @Then("product price should be displayed")
    public void product_price_should_be_displayed() {
        Assert.assertTrue(
                productDetails.isProductPriceDisplayed(),
                "Product price not displayed"
        );
    }

    @Then("product images should be displayed")
    public void product_images_should_be_displayed() {
        Assert.assertTrue(
                productDetails.areProductImagesDisplayed(),
                "Product images not displayed"
        );
    }

    @Then("product description section should be visible")
    public void product_description_section_should_be_visible() {
        Assert.assertTrue(
                productDetails.isProductDescriptionDisplayed(),
                "Product description section not visible"
        );
    }
}