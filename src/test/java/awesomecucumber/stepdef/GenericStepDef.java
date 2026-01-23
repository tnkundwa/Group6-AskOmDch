package awesomecucumber.stepdef;

import awesomecucumber.constants.EndPoint;
import awesomecucumber.context.TestContext;
import awesomecucumber.pages.MensPage;
import awesomecucumber.pages.PageFactoryManager;
import awesomecucumber.pages.StorePage;
import awesomecucumber.pages.WomensPage;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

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
            case "store" -> storePage.load(EndPoint.STORE.url);~
            case "men" -> mensPage.loadCategory("men");
            case "women" -> womensPage.loadCategory("women");
            default -> throw new IllegalArgumentException("Unknown page: " + pages);
        }
    }

    @When("I click on the {string}")
    public void iClickOnThe(String arg0) {

    }

    @Then("I should see the Product details page")
    public void iShouldSeeTheProductDetailsPage() {
        // Write code here that turns the phrase above into concrete actions
        throw new PendingException();
    }
}
