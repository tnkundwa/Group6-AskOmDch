package awesomecucumber.stepdef;


import awesomecucumber.constants.EndPoint;
import awesomecucumber.context.TestContext;
import awesomecucumber.domainobjects.Product;
import awesomecucumber.pages.CartPage;
import awesomecucumber.pages.PageFactoryManager;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.util.List;

import static org.junit.Assert.assertTrue;

public class ViewCartStepDef {
    private final CartPage cartPage;
    private final TestContext context;

    public ViewCartStepDef(TestContext context) {
        cartPage = PageFactoryManager.getCartPage(context.driver);
        this.context = context;

    }
    @Given("the application is up and running")
    public void the_application_is_up_and_running() {
        cartPage.load(EndPoint.STORE.url);
    }
    @Given("I have added the following products to the cart")
    public void i_have_added_at_least_one_product_to_the_cart(List<Product> products) {
        for(Product product : products) {
            cartPage.addToCartByProductName(products);
        }
    }


    @When("I click on the cart icon")
    public void i_click_on_the_cart_icon() {
        cartPage.clickOnCartIcon();
    }
    @When("I hover over the cart icon")
    public void i_hover_over_the_cart_icon() {
        cartPage.hoverOnCartIcon();
    }

    @Then("I should be redirected to the cart page")
    public void i_should_be_redirected_to_the_cart_page() {
        assertTrue("Incorrect cart title",cartPage.getCartTitle());
    }
    @Then("I should see the mini cart dropdown displayed")
    public void i_should_see_the_mini_dropdown_displayed() {
        assertTrue("Incorrect mini dropdown displayed",cartPage.isMiniCartDisplayed());
    }
}