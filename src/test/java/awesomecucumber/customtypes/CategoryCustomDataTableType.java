package awesomecucumber.customtypes;

import awesomecucumber.domainobjects.Category;
import io.cucumber.java.ParameterType;

public class CategoryCustomDataTableType {
    @ParameterType(".*")
    public static Category category(String category) {
        return new Category(category);
    }

}
