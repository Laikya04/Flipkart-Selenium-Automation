package stepdefinitions;

import pages.SortingPage;
import io.cucumber.java.en.*;
import org.testng.Assert;

public class SortingSteps {

    SortingPage sortingPage;

    @When("user sorts products by price low to high")
    public void sort_low_to_high() {
        sortingPage = new SortingPage();
        sortingPage.sortByLowToHigh();
    }

    @Then("products should be sorted in ascending order")
    public void verify_ascending_sort() {
        Assert.assertTrue(
                sortingPage.isSortedAscending(),
                "Products are not sorted Low to High"
        );
    }

    @When("user sorts products by price high to low")
    public void sort_high_to_low() {
        sortingPage = new SortingPage();
        sortingPage.sortByHighToLow();
    }

    @Then("products should be sorted in descending order")
    public void verify_descending_sort() {
        Assert.assertTrue(
                sortingPage.isSortedDescending(),
                "Products are not sorted High to Low"
        );
    }

    @When("user sorts products by popularity")
    public void sort_by_popularity() {
        sortingPage = new SortingPage();
        sortingPage.sortByPopularity();
    }

    @Then("products should be sorted by popularity")
    public void verify_popularity_sort() {
        Assert.assertTrue(
                sortingPage.areProductsVisible(),
                "Products are not visible after popularity sort"
        );
    }

    @Then("product list should refresh after sorting")
    public void verify_product_list_refresh() {
        Assert.assertTrue(
                sortingPage.areProductsVisible(),
                "Product list not visible after sorting"
        );
    }
}