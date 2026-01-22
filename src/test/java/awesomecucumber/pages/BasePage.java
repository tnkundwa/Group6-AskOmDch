package awesomecucumber.pages;

import awesomecucumber.constants.EndPoint;
import awesomecucumber.utils.ConfigLoader;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BasePage {
    protected WebDriver driver;
    protected WebDriverWait wait;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    public void load(String endPoint) {
        driver.get(ConfigLoader.getInstance().getBaseUrl() + endPoint);
    }

    public void loadCategory(String categorySlug) {
        load(EndPoint.PRODUCT_CATEGORY.url + "/" + categorySlug);
    }

    public void loadProduct(String productSlug) {
        load(EndPoint.PRODUCT_DETAILS.url + "/" + productSlug);
    }
}
