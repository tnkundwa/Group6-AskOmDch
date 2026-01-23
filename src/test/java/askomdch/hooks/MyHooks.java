package askomdch.hooks;

import askomdch.context.TestContext;
import askomdch.factory.DriverFactory;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import org.openqa.selenium.WebDriver;


public class MyHooks {
    private WebDriver driver;
    private TestContext context;

    public MyHooks(TestContext context) {
        this.context = context;
    }

    @Before
    public void setUp() {
        driver = DriverFactory.initializeDriver("chrome");
        context.driver = driver;
    }

    @After
    public void tearDown() {
        //driver.quit();
    }
}