package stepdefinitions;

import io.cucumber.java.en.*;
import org.testng.Assert;
import pages.ProductListingPage;

public class ProductListingSteps {

    ProductListingPage listing = new ProductListingPage();
    int beforeCount;

    @Then("multiple products should be displayed")
    public void multiple_products_should_be_displayed() {
        Assert.assertTrue(listing.areProductsDisplayed());
        beforeCount = listing.getProductCount();
    }

    @When("user applies price filter")
    public void user_applies_price_filter() {
        listing.applyPriceFilter();
    }

    @Then("products should be filtered by price")
    public void products_should_be_filtered_by_price() {
        int after = listing.getProductCount();
        Assert.assertNotEquals(after, beforeCount);
        beforeCount = after;
    }

    @When("user applies brand filter")
    public void user_applies_brand_filter() {
        listing.applyBrandFilter();
    }

    @Then("products should be filtered by brand")
    public void products_should_be_filtered_by_brand() {
        int after = listing.getProductCount();
        Assert.assertNotEquals(after, beforeCount);
        beforeCount = after;
    }

    @When("user clears all filters")
    public void user_clears_all_filters() {
        listing.clearAllFilters();
    }

    @Then("product results should be reset")
    public void product_results_should_be_reset() {
        int after = listing.getProductCount();
        Assert.assertNotEquals(after, beforeCount);
    }

    @Then("product count should change")
    public void product_count_should_change() {
        int after = listing.getProductCount();
        Assert.assertNotEquals(after, beforeCount);
    }
}