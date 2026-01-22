package awesomecucumber.pages;

import awesomecucumber.domainobjects.Product;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
import java.util.Objects;

public class CartPage extends BasePage {

    @FindBy(css = "a.cart-container")
    private WebElement cartIcon;
    @FindBy(css = "a.add_to_cart_button")
    public List<WebElement> addToCartButtons;
    @FindBy(css = "h1.has-text-align-center")
    public WebElement cartTitle;
    @FindBy(css = ".woocommerce-mini-cart")
    private WebElement miniCart;

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public void clickOnCartIcon() {
        cartIcon.click();
    }

    public void hoverOnCartIcon() {
        Actions actions = new Actions(driver);
        actions.moveToElement(cartIcon).perform();
    }

    public boolean isMiniCartDisplayed() {
        return miniCart.isDisplayed();
    }

    public boolean getCartTitle() {
        return cartTitle.isDisplayed();
    }

    public void addToCartByProductName(List<Product> products) {

            for (Product product : products) {
                for (WebElement button : addToCartButtons) {
                    if (button.getAttribute("aria-label").contains(product.getName())) {
                        button.click();
                        break;
                    }
                }

        }

    }
}