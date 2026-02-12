package stepdefinitions;

import org.testng.Assert;

import base.DriverFactory;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.NavigationPage;

public class NavigationSteps {

	NavigationPage navigationPage = new NavigationPage(DriverFactory.getDriver());

	@When("User clicks on {string} category")
	public void user_clicks_on_category(String category) {
		navigationPage.clickCategory(category);
	}

	@Then("Category page should be displayed")
	public void category_page_should_be_displayed() {

		Assert.assertTrue(navigationPage.isCategoryPageDisplayed("mobile-phones-store"), "Category page not displayed");
	}

	@When("User clicks on Flipkart logo")
	public void user_clicks_on_flipkart_logo() {
		navigationPage.clickLogo();
	}

	@Then("Home page should be displayed")
	public void home_page_should_be_displayed() {
		Assert.assertTrue(navigationPage.isHomePageDisplayed(), "Home page not displayed");
	}
}