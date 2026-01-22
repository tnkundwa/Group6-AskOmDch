package awesomecucumber.pages;

import org.openqa.selenium.WebDriver;

public class PageFactoryManager {
    private static StorePage storePage;
    private static CartPage cartPage;
    private static CheckoutPage checkoutPage;
    private static AccountsPage accountsPage;
    private static MensPage mensPage;
    private static WomensPage womenPage;

    public static StorePage getStorePage(WebDriver driver) {
        return storePage == null ? new StorePage(driver) : storePage;
    }

    public static CartPage getCartPage(WebDriver driver) {
        return cartPage == null ? new CartPage(driver) : cartPage;
    }

    public static CheckoutPage getCheckoutPage(WebDriver driver) {
        return checkoutPage == null ? new CheckoutPage(driver) : checkoutPage;
    }

    public static AccountsPage getAccountsPage(WebDriver driver) {
        return accountsPage == null ? new AccountsPage(driver) : accountsPage;
    }

    public static MensPage getMensPage(WebDriver driver) {
        return mensPage == null ? new MensPage(driver) : mensPage;
    }

    public static WomensPage getWomenPage(WebDriver driver) {
        return womenPage == null ? new WomensPage(driver) : womenPage;
    }
}
