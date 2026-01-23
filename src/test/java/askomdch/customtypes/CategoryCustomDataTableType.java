package askomdch.customtypes;

import askomdch.domainobjects.Category;
import io.cucumber.java.ParameterType;

public class CategoryCustomDataTableType {
    @ParameterType(".*")
    public static Category category(String category) {
        return new Category(category);
    }

}
