package awesomecucumber.stepdef;

import awesomecucumber.constants.EndPoint;
import awesomecucumber.context.TestContext;
import awesomecucumber.pages.MensPage;
import awesomecucumber.pages.PageFactoryManager;
import awesomecucumber.pages.StorePage;
import awesomecucumber.pages.WomensPage;
import io.cucumber.java.en.Given;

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
}
