package stepdefinitions;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import pages.FooterPage;

public class FooterSteps {

    FooterPage footer = new FooterPage();

    @When("user scrolls to footer")
    public void user_scrolls_to_footer() {
        footer.scrollToFooter();
    }

    @Then("footer section should be displayed")
    public void footer_section_should_be_displayed() {
        Assert.assertTrue(
                footer.isFooterDisplayed(),
                "Footer section not displayed"
        );
    }

    @Then("footer links should be displayed")
    public void footer_links_should_be_displayed() {
        Assert.assertTrue(
                footer.areFooterLinksDisplayed(),
                "Footer links not displayed"
        );
    }
}