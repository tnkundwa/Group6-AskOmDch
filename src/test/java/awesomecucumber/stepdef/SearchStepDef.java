package awesomecucumber.stepdef;

import awesomecucumber.context.TestContext;
import awesomecucumber.domainobjects.Product;
import awesomecucumber.domainobjects.SearchProduct;
import awesomecucumber.pages.PageFactoryManager;
import awesomecucumber.pages.StorePage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class SearchStepDef {
    private final StorePage storepage;
    public SearchStepDef(TestContext context) {
        storepage = PageFactoryManager.getStorePage(context.driver);
    }
    @And("I click on the search button")
    public void clicksSearchButton() {
         storepage.clickSearch();
    }

    @When("I enter {searchProduct} in the search field")
    public void interInSearchField(SearchProduct searchProduct) {
        storepage.enterProduct(searchProduct.getProductName());
    }
    @Then("I should see only  {searchProduct} on the storePage")
    public void searchResult(SearchProduct searchProduct) {
         storepage.searchResult(searchProduct.getProductName());
    }
}
