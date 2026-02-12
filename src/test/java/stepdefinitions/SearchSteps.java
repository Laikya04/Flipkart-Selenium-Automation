package stepdefinitions;

import base.DriverFactory;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import pages.SearchPage;

public class SearchSteps {

    SearchPage searchPage;

    @When("user searches for product {string}")
    public void user_searches_for_product(String product) throws InterruptedException {
        searchPage = new SearchPage(DriverFactory.getDriver()); // ✅ ONLY correct way
        searchPage.searchProduct(product);
    }

    @Then("search should be performed successfully")
    public void search_should_be_performed_successfully() {
        Assert.assertTrue(searchPage.isSearchPerformed(),
                "Search action was not performed");
    }

    @Then("search results page should be displayed")
    public void search_results_page_should_be_displayed() {
        Assert.assertTrue(searchPage.isSearchResultsPageDisplayed(),
                "Search results page not displayed");
    }

    @Then("products should be displayed for the search")
    public void products_should_be_displayed_for_the_search() {
        Assert.assertTrue(searchPage.areProductsDisplayed(),
                "Products are not displayed");
    }
}