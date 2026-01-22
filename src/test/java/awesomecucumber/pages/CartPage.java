package awesomecucumber.pages;

import awesomecucumber.domainobjects.Product;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.interactions.Actions;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class CartPage extends BasePage {
    @FindBy(css = ".product-name a")
    private WebElement productNameFld;
    @FindBy(css = "input[type = 'number']")
    private WebElement productQuantityFld;
    @FindBy(css = ".checkout-button")
    private WebElement checkoutBtn;

    @FindBy(css = "a.cart-container")
    private WebElement cartIcon;
    @FindBy(css = "a.add_to_cart_button")
    public List<WebElement> addToCartButtons;
    @FindBy(css = "h1.has-text-align-center")
    public WebElement cartTitle;
    @FindBy(css = ".woocommerce-mini-cart")
    private WebElement miniCart;
    //deleting an item
    @FindBy(css = "tr.woocommerce-cart-form__cart-item.cart_item")
    private List<WebElement> cartItemRows;
    @FindBy(css = "td.product-name a")
    private List<WebElement> productName;
    @FindBy(css = "td.product-quantity input[type='number']")
    private WebElement productQuantity;
    @FindBy(css = "td.product-remove a")
    private List<WebElement> removeBtn;
    @FindBy(xpath = ".//div[contains(text(), 'removed')]")
    private WebElement confirmRemoveText;
    @FindBy(xpath = ".//a[text() = 'Undo?']")
    private WebElement undoBtn;

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public String getProductName() {
        return productNameFld.getText();
    }

    public int getProductQuantity() {
        return (Integer.parseInt(Objects.requireNonNull(productQuantityFld.getAttribute("value"))));
    }

    public void goToCheckoutPage() {
        checkoutBtn.click();
    }

    public List<String> allProductNames() {
        return productName.stream().map(WebElement::getText).collect(Collectors.toList());
    }

    public void deleteProduct(String productName) {
        int productPosition = allProductNames().indexOf(productName);
        removeBtn.get(productPosition).click();
        wait.until(ExpectedConditions.visibilityOf(confirmRemoveText));
    }

    public List<WebElement> allProductQuantity() {
        return removeBtn;
    }

    public void undoDelete() {
        wait.until(ExpectedConditions.elementToBeClickable(undoBtn)).click();
        wait.until(ExpectedConditions.invisibilityOf(undoBtn));
    }

    public String getConfirmRemoveText() {
        wait.until(ExpectedConditions.visibilityOf(confirmRemoveText));
        return confirmRemoveText.getText();
    }

    public boolean undoDisplayed() {
        return undoBtn.isDisplayed();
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