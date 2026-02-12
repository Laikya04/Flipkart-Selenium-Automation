package stepdefinitions;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import base.DriverFactory;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.CartPage;

import java.util.Set;

public class CartSteps {

    WebDriver driver = DriverFactory.getDriver();
    CartPage cartPage = new CartPage(driver);

    String parentWindow;
    String initialQuantity;

    // ================= BACKGROUND STEPS =================

    @Given("User launches Flipkart application")
    public void user_launches_flipkart_application() {
        driver.get("https://www.flipkart.com");
    }

    @Given("User closes login popup")
    public void user_closes_login_popup() {
        try {
            driver.findElement(By.xpath("//button[contains(text(),'✕')]")).click();
        } catch (Exception e) {
            // popup may not appear
        }
    }

    @Given("User searches for {string}")
    public void user_searches_for(String product) {
        driver.findElement(By.name("q"))
              .sendKeys(product + Keys.ENTER);
    }

    @Given("User selects the first product")
    public void user_selects_the_first_product() {
        parentWindow = driver.getWindowHandle();
        driver.findElement(By.xpath("(//div[@data-id])[1]")).click();
    }

    @Given("User switches to product window")
    public void user_switches_to_product_window() {
        Set<String> windows = driver.getWindowHandles();
        for (String win : windows) {
            if (!win.equals(parentWindow)) {
                driver.switchTo().window(win);
                break;
            }
        }
    }

    // ================= CART STEPS =================

    @When("User clicks on Add to Cart button")
    public void user_clicks_on_add_to_cart_button() {
        cartPage.clickAddToCart();
    }

    @Then("User should be navigated to Cart page")
    public void user_should_be_navigated_to_cart_page() {
        Assert.assertTrue(cartPage.isCartPageDisplayed(),
                "Cart page is not displayed");
    }

    @Then("Product should be added successfully")
    public void product_should_be_added_successfully() {
        Assert.assertTrue(cartPage.isProductAdded(),
                "Product not added to cart");
    }

    @Then("Cart item count should be updated")
    public void cart_item_count_should_be_updated() {
        Assert.assertTrue(cartPage.isCartItemCountUpdated(),
                "Cart item count not updated");
    }

    @Given("Product is already added to cart")
    public void product_is_already_added_to_cart() {
        cartPage.clickAddToCart();
        cartPage.openCartPage();
    }

    @When("User increases the product quantity")
    public void user_increases_the_product_quantity() {
        initialQuantity = cartPage.getQuantityValue();
        cartPage.increaseQuantity();
    }

    @Then("Product quantity should be increased")
    public void product_quantity_should_be_increased() {
        Assert.assertNotEquals(cartPage.getQuantityValue(),
                initialQuantity,
                "Quantity not increased");
    }

    @When("User decreases the product quantity")
    public void user_decreases_the_product_quantity() {
        int qty = Integer.parseInt(cartPage.getQuantityValue());
        if (qty == 1) {
            cartPage.increaseQuantity();
        }
        initialQuantity = cartPage.getQuantityValue();
        cartPage.decreaseQuantity();
    }

    @Then("Product quantity should be decreased")
    public void product_quantity_should_be_decreased() {
        Assert.assertNotEquals(cartPage.getQuantityValue(),
                initialQuantity,
                "Quantity not decreased");
    }

    @When("User removes the product from cart")
    public void user_removes_the_product_from_cart() {
        cartPage.removeProduct();
    }

    @Then("Product should be removed successfully")
    public void product_should_be_removed_successfully() {
        Assert.assertTrue(cartPage.isCartEmpty(),
                "Product not removed from cart");
    }

    @Given("Cart is empty")
    public void cart_is_empty() {
        cartPage.openCartPage();
        if (!cartPage.isCartEmpty()) {
            cartPage.removeProduct();
        }
    }

    @Then("Empty cart message should be displayed")
    public void empty_cart_message_should_be_displayed() {
        Assert.assertTrue(cartPage.isCartEmpty(),
                "Empty cart message not displayed");
    }
}