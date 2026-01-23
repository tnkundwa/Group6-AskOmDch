package awesomecucumber.stepdef;

import awesomecucumber.constants.EndPoint;
import awesomecucumber.constants.MyConstants;
import awesomecucumber.context.TestContext;
import awesomecucumber.pages.CartPage;
import awesomecucumber.pages.PageFactoryManager;
import awesomecucumber.pages.StorePage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;

public class RemoveFromCartStepDef {
    private final WebDriver driver;
    private final CartPage cartPage;
    private final StorePage storePage;

    public RemoveFromCartStepDef(TestContext context) {
        driver = context.driver;
        cartPage = PageFactoryManager.getCartPage(context.driver);
        storePage = PageFactoryManager.getStorePage(context.driver);
    }

    @Given("the customer has at least one product in the cart")
    public void theCustomerHasAtLeastOneProductInTheCart() {
        storePage.load(EndPoint.STORE.url);
        storePage.addToCart("Basic Blue Jeans");
        driver.navigate().back();
        storePage.addToCart("Dark Brown Jeans");
        driver.navigate().back();
        storePage.addToCart("Blue Shoes");
    }

    @And("is on the cart page")
    public void isOnTheCartPage() {
        cartPage.load(MyConstants.CART);
    }

    @When("the customer deletes one of the products from the cart")
    public void theCustomerDeletesOneOfTheProductsFromTheCart() {
        cartPage.deleteProduct("Dark Brown Jeans");
    }

    @Then("the product should be removed from the cart")
    public void theProductShouldBeRemovedFromTheCart() {
        Assert.assertFalse(cartPage.allProductNames().contains("Dark Brown Jeans"));
    }

    @And("a confirmation text should be displayed")
    public void aConfirmationTextShouldBeDisplayed() {
        Assert.assertTrue(cartPage.getConfirmRemoveText().contains("removed. Undo?"));
    }

    @And("an undo link should be displayed")
    public void anUndoLinkShouldBeDisplayed() {
        Assert.assertTrue(cartPage.undoDisplayed());
    }

    @When("the user clicks on the undo link")
    public void theUserClicksOnTheUndoLink() {
        cartPage.undoDelete();
    }

    @Then("the product should be back in the cart")
    public void theProductShouldBeBackInTheCart() {
        Assert.assertTrue(cartPage.allProductNames().contains("Dark Brown Jeans"));
    }
}
