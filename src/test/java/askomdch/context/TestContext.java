package askomdch.context;

import askomdch.domainobjects.BillingDetails;
import askomdch.domainobjects.Customer;
import askomdch.domainobjects.Product;
import org.openqa.selenium.WebDriver;

public class TestContext {
    public WebDriver driver;
    public BillingDetails billingDetails;
    public Customer customer;
    public Product product;
}
