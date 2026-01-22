package awesomecucumber.constants;

public enum EndPoint {
    STORE("/store"),
    ACCOUNTS("/account"),
    PRODUCT_CATEGORY("/product-category");

    public final String url;

    EndPoint(String url) {
        this.url = url;
    }
}
