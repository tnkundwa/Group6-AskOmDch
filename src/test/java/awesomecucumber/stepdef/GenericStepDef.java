package awesomecucumber.stepdef;

import awesomecucumber.constants.EndPoint;
import awesomecucumber.context.TestContext;
import awesomecucumber.domainobjects.Product;
import awesomecucumber.pages.MensPage;
import awesomecucumber.pages.PageFactoryManager;
import awesomecucumber.pages.StorePage;
import awesomecucumber.pages.WomensPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;

public class GenericStepDef {
    private final TestContext context;
    private final StorePage storePage;
    private final MensPage mensPage;
    private final WomensPage womensPage;

    public GenericStepDef(TestContext context) {
        storePage = PageFactoryManager.getStorePage(context.driver);
        mensPage = PageFactoryManager.getMensPage(context.driver);
        womensPage = PageFactoryManager.getWomenPage(context.driver);
        this.context = context;
    }

    @Given("I'm on the {string} Page")
    public void iMOnThePage(String pages) throws InterruptedException {
        switch (pages.toLowerCase()) {
            case "store" -> storePage.load(EndPoint.STORE.url);
            case "men" -> mensPage.loadCategory("men");
            case "women" -> womensPage.loadCategory("women");
            default -> throw new IllegalArgumentException("Unknown page: " + pages);
        }
    }

    @When("I click on the {product}")
    public void iClickOnThe(Product product) {
        context.product = product;
        storePage.clickOnProduct(product);
    }

    @Then("I should see the Product details page")
    public void iShouldSeeTheProductDetailsPage() {
        Assert.assertTrue(storePage.isProductImage());
        Assert.assertTrue(storePage.isProductTitle());
        Assert.assertEquals(context.product.getName(), storePage.getProductTitle());
    }
}
