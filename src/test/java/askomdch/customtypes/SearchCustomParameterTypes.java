package askomdch.customtypes;

import askomdch.domainobjects.SearchProduct;
import io.cucumber.java.ParameterType;

public class SearchCustomParameterTypes {
    @ParameterType(".*")
    public SearchProduct searchProduct(String searchProduct) {
        return new SearchProduct(searchProduct);
    }
}
