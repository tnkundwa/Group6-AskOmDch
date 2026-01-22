package awesomecucumber.stepdef;

import awesomecucumber.context.TestContext;
import awesomecucumber.domainobjects.Category;
import awesomecucumber.pages.PageFactoryManager;
import awesomecucumber.pages.StorePage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class CategoryStepDef {

    private final StorePage storepage;
    public CategoryStepDef(TestContext context) {
        storepage = PageFactoryManager.getStorePage(context.driver);
    }

    @When("input the category {category}")
    public void inputTheCategory(Category category) {
        storepage.selectCategory(category.getCategory());
    }
    @Then("I should see the products in the category {category} only")
    public void iShouldSeeSelectedProductOnly(Category category) {
        storepage.verifyCategory(category.getCategory());
    }

}
