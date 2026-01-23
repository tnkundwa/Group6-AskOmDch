package askomdch.stepdef;

import askomdch.constants.EndPoint;
import askomdch.context.TestContext;
import askomdch.domainobjects.Product;
import askomdch.pages.MensPage;
import askomdch.pages.PageFactoryManager;
import askomdch.pages.StorePage;
import askomdch.pages.WomensPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;

public class GenericStepDef {
    private TestContext testContext;
    private StorePage storePage;
    private WebDriver driver;

    public GenericStepDef(TestContext testContext, WebDriver driver) {
        this.testContext = testContext;
        this.driver = driver;
        storePage = new StorePage(driver);
    }

    @Given("I'm on the {string} Page")
    public void iMOnThePage(String pageName) {
        switch(pageName.toLowerCase()){
            case "store" -> {
                StorePage storePage = new StorePage();
            }
        }
    }
}
