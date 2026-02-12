package stepdefinitions;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import pages.SessionValidationPage;

public class SessionSteps {

    SessionValidationPage session = new SessionValidationPage();

    @When("user refreshes the page")
    public void user_refreshes_the_page() {
        session.refreshPage();
    }

    @Then("session should remain active")
    public void session_should_remain_active() {
        Assert.assertTrue(
                session.isSessionActive(),
                "Session is not active after refresh"
        );
    }

    @When("user navigates back")
    public void user_navigates_back() {

        // perform a simple navigation first
        session.performSearch();

        // now navigate back
        session.navigateBack();
    }
}